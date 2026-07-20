//package com.venomcoding.venom_coding_api.coding.domain.spec;
//
//import com.venomcoding.venom_coding_api.coding.domain.model.Term;
//import jakarta.persistence.criteria.JoinType;
//import org.springframework.data.jpa.domain.Specification;
//
//import java.util.List;
//
//public class TermSpecifications {
//    public TermSpecifications() {
//    }
//
//    public static Specification<Term> activeOnly(boolean activeOnly) {
//        return (root, q, cb) -> activeOnly ? cb.isTrue(root.get("active")) : cb.conjunction();
//    }
//
//    public static Specification<Term> nameLike(String q) {
//        if (q == null || q.isBlank()) return (root, query, cb) -> cb.conjunction();
//        String pattern = "%" + q.toLowerCase() + "%";
//        return (root, query, cb) -> cb.like(cb.lower(root.get("name")), pattern);
//    }
//
//    public static Specification<Term> scopesIn(List<String> scopeKeys) {
//        if (scopeKeys == null || scopeKeys.isEmpty()) return (r, q, cb) -> cb.conjunction();
//        return (root, query, cb) -> {
//            query.distinct(true);
//            var tsJoin = root.join("termScopes", JoinType.INNER);
//            var sJoin  = tsJoin.join("scope", JoinType.INNER); // ScopeLut
//            return sJoin.get("key").in(scopeKeys);
//        };
//    }
//
//    public static Specification<Term> subsetsIn(List<String> subsetNames) {
//        if (subsetNames == null || subsetNames.isEmpty()) return (r, q, cb) -> cb.conjunction();
//        return (root, query, cb) -> {
//            query.distinct(true);
//            var tsub = root.join("termSubsets", JoinType.INNER);
//            var s    = tsub.join("subset", JoinType.INNER);
//            return s.get("name").in(subsetNames);
//        };
//    }
//
//    public static Specification<Term> speciesEquals(Long speciesId) {
//        if (speciesId == null) return (r, q, cb) -> cb.conjunction();
//        return (root, query, cb) -> {
//            // 1:1 optional: LEFT join to allow the filter to work only when present
//            var tsm = root.join("speciesMap", JoinType.INNER);
//            return cb.equal(tsm.get("species").get("id"), speciesId);
//        };
//    }
//}
