package com.anahata.util.search.jpa;

import com.anahata.util.search.FullTextCriteria;
import com.anahata.util.search.tokens.SearchToken;
import com.anahata.util.search.pojo.Searchable;
import java.util.*;
import javax.persistence.Embeddable;
import javax.persistence.criteria.*;
import javax.persistence.metamodel.*;
import javax.persistence.metamodel.Type.PersistenceType;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.Validate;

/**
 * Convenience methods to create JPA dynamic search queries and sort search results.
 *
 * @author pablo
 */
@Slf4j
public class JPASearchUtils {
    /**
     * Creates a single JPA Predicate which is an OR of all predicates given by
     * {@link #googleSearchImpl(javax.persistence.criteria.CriteriaBuilder, javax.persistence.criteria.From, java.lang.String[], boolean)}
     * after tokenizing the query with {@link #tokenize(java.lang.String) }
     *
     * @param cb The criteria builder
     * @param from the root of the query from where to start building predicates
     * @param criteria the search criteria
     * @return a list of all created predicates.
     */
    public static Predicate makeFullTextPredicate(CriteriaBuilder cb, From from, FullTextCriteria criteria) {
        Validate.notNull(cb, "cb is required");
        Validate.notNull(from, "from is required");
        Validate.notNull(criteria, "from is required");


        if (criteria.isMatchAllTokens() && criteria.getSearchTokens().getPrimalTokens().size() > 1) {
            List<Predicate> andsPredicate = new ArrayList<>();
            for (SearchToken token : criteria.getSearchTokens().getPrimalTokens()) {
                List<Predicate> predicates = buildFullTextPredicates(cb, from, Collections.singletonList(token),
                        criteria.isExpandSearch());
                Predicate orsPredicate = cb.or(predicates.toArray(new Predicate[predicates.size()]));
                andsPredicate.add(orsPredicate);
            }
            return cb.and(andsPredicate.toArray(new Predicate[andsPredicate.size()]));
        } else {
            List<Predicate> orsPredicate = buildFullTextPredicates(cb, from,
                    criteria.getSearchTokens().getPrimalTokens(), criteria.isExpandSearch());
            return cb.or(orsPredicate.toArray(new Predicate[orsPredicate.size()]));
        }

    }

    /**
     * Creates a list of JPA predicates that represent a <tt>LIKE</tt> expression for all tokens in all fields with
     * optional recursion over JOIN expressions.
     *
     * <tt>field1 LIKE '%token1%' OR field1 like '%token2%' OR field2 like '%token1%' OR field2 like '%token2%'</tt>...
     *
     * @param cb The criteria builder
     * @param from the root of the query from where to start building predicates
     * @param tokens the tokens we are searching for
     * @param recurseJoins if true and the <tt>from</tt> expresion has joins, it will recursively expand over all joins
     * creating the same OR/LIKE predicates.
     * @return a list of all created predicates.
     */
    private static List<Predicate> buildFullTextPredicates(CriteriaBuilder cb, From from, List<SearchToken> tokens,
            boolean recurseJoins) {
        Validate.notNull(cb, "cb is required");
        Validate.notNull(from, "from is required");
        Validate.notNull(tokens, "tokens is required");
        Validate.isTrue(tokens.size() > 0, "tokens must contain at least one token ");

        List<Predicate> ret = new ArrayList<>();
        Bindable model = from.getModel();
        ManagedType entityType = null;
        
        if (model instanceof EntityType) {
            entityType = (EntityType) model;
        } else if (model instanceof PluralAttribute) {
            PluralAttribute la = (PluralAttribute) model;

            if (la.getElementType() instanceof ManagedType) {
                entityType = (ManagedType) la.getElementType();
            }
        }

        if (entityType != null) {
            for (Attribute att : (Set<Attribute>) entityType.getAttributes()) {                
                addPredicates(cb, from, att, tokens, ret);
            }

            if (recurseJoins) {
                for (Object o : from.getJoins()) {
                    ret.addAll(buildFullTextPredicates(cb, ((Join) o), tokens, true));
                }
            }
        }

        return ret;
    }

    /**
     * Creates the predicates for a given attribute. If the attribute is an embeddable type, it recurses over the
     * embedded attributes.
     *
     * @param cb
     * @param path the path to the attribute
     * @param att the attribute
     * @param tokens the tokens
     * @param buffer the predicates buffer
     */
    private static void addPredicates(CriteriaBuilder cb, Path path, Attribute att, List<SearchToken> tokens,
            List<Predicate> buffer) {

        if (att instanceof SingularAttribute) {

            SingularAttribute sa = (SingularAttribute) att;

            if (sa.isVersion()) {
                return;
            }

            PersistenceType persistenceType = sa.getType().getPersistenceType();

            if (isSearchableType(sa.getJavaType()) && (persistenceType == Type.PersistenceType.BASIC || persistenceType == Type.PersistenceType.EMBEDDABLE)) {

                for (SearchToken token : tokens) {

                    if (sa.getType() instanceof EmbeddableType) {
                        EmbeddableType et = (EmbeddableType) sa.getType();
                        //System.out.println(et.getAttributes());
                        for (Attribute embeddedAtt : (Set<Attribute>) et.getAttributes()) {
                            addPredicates(cb, path.get(sa), embeddedAtt, tokens, buffer);
                        }
                    } else {                        
                        //TODO: Review using MYSQL MATCH function with cb.function
                        //TODO: Would it be better to use exact matches for @Ids of type numberic rather than LIKE matches
                        //TODO can improve performance on numeric types where the token is not a numeric
                        if (att.getJavaType().equals(Long.class) || att.getJavaType().equals(Integer.class)) {
                            buffer.add(cb.equal(cb.lower(path.get(sa)), token.getToken()));                            
                        } else {
                            buffer.add(cb.like(cb.lower(path.get(sa)), "%" + token.getToken() + "%"));
                        }
                    }
                }

            }

        }
    }

    /**
     * Determines whether a java type is searchable for a google-search like jpa query. The implementation returns true
     * if the class is a subclass of java.lang.Number, a String or implements Searchable.
     *
     * TODO: dates?
     *
     * @param type the java type
     * @return true if it is searchable
     */
    public static boolean isSearchableType(Class type) {
        if (Number.class.isAssignableFrom(type)) {
            return true;
        }

        if (String.class.equals(type)) {
            return true;
        }

        if (Searchable.class.isAssignableFrom(type)) {
            return true;
        }

        if (type.isAnnotationPresent(Embeddable.class)) {
            return true;
        }

        return false;
    }
}
