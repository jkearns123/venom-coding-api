package com.venomcoding.venom_coding_api.coding.presentation;

import com.venomcoding.venom_coding_api.coding.application.TermSearchService;
import com.venomcoding.venom_coding_api.coding.application.TermService;
import com.venomcoding.venom_coding_api.coding.application.dto.TermLinkDto;
import com.venomcoding.venom_coding_api.coding.application.dto.TermSearchCriteria;
import com.venomcoding.venom_coding_api.coding.application.dto.TermSearchResultDto;
import com.venomcoding.venom_coding_api.coding.presentation.dto.TaxonomyDto;
import com.venomcoding.venom_coding_api.infrastructure.config.SecurityUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/venom/terms")
public class TermController {
    private final TermSearchService termSearchService;
    private final TermService termService;

    public TermController(TermSearchService termSearchService, TermService termService) {
        this.termSearchService = termSearchService;
        this.termService = termService;
    }

    /**
     * Searches for terms based on various criteria such as name, active status, scopes, and subsets.
     * Results are paginated and sorted by name in ascending order.
     * Accessible only to users with the admin and user role.
     *
     * @param name the name or partial name to search for (optional)
     * @param activeOnly if true, only active terms are returned (optional)
     * @param scopes list of scopes to filter terms by (optional)
     * @param subsets list of subsets to filter terms by (optional)
     * @param page the page number to retrieve (default is 0)
     * @param size the number of items per page (default is 20)
     * @return a page of TermSearchResultDto matching the search criteria
     */
    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "', '" + SecurityUtils.ROLE_USER + "')")
    @GetMapping("/search")
    public Page<TermSearchResultDto> search(@RequestParam(name = "q", required = false) String name, @RequestParam(name = "activeOnly", required = false) Boolean activeOnly, @RequestParam(name = "scopes", required = false) List<String> scopes, @RequestParam(name = "subsets", required = false) List<String> subsets, @RequestParam(name = "page", defaultValue = "0") int page, @RequestParam(name = "size", defaultValue = "20") int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());

        TermSearchCriteria criteria = new TermSearchCriteria();
        criteria.setName(name);
        criteria.setActiveOnly(activeOnly);
        criteria.setScopes(scopes);
        criteria.setSubsets(subsets);

        return termSearchService.search(criteria, pageable);
    }

    /**
     * Retrieves all available subsets for terms.
     * Accessible only to users with the admin and user role.
     *
     * @return a list of all subset names
     */
    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "', '" + SecurityUtils.ROLE_USER + "')")
    @GetMapping("/subsets")
    public List<String> getAllSubsets() {
        return termSearchService.getAllSubsets();
    }

    /**
     * Retrieves all available scopes for terms.
     * Accessible only to users with the admin and user role.
     *
     * @return a list of all scope names
     */
    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "', '" + SecurityUtils.ROLE_USER + "')")
    @GetMapping("/scopes")
    public List<String> getAllScopes() {
        return termSearchService.getAllScopes();
    }

    @GetMapping("/taxonomy/{termId}")
    public TaxonomyDto getTaxonomy(@PathVariable Long termId) {
        return termSearchService.getTaxonomy(termId);
    }

    /**
     * Counts the number of terms associated with a single subset.
     * Accessible only to users with the admin and user role.
     *
     * @param subsetName the name of the subset to count terms for
     * @return ResponseEntity containing the count of terms in the specified subset
     */
    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "', '" + SecurityUtils.ROLE_USER + "')")
    @GetMapping("/count-by-subset")
    public ResponseEntity<Long> countTermsBySubset(@RequestParam String subsetName) {
        long count = termSearchService.countTermsBySubsetName(subsetName);
        return ResponseEntity.ok(count);
    }

    /**
     * Counts the number of terms associated with multiple subsets.
     * Accessible only to users with the admin and user role.
     *
     * @param subsetNames the list of subset names to count terms for
     * @return ResponseEntity containing the total count of terms across the specified subsets
     */
    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "', '" + SecurityUtils.ROLE_USER + "')")
    @GetMapping("/count-by-subsets")
    public ResponseEntity<Long> countTermsBySubsets(@RequestParam List<String> subsetNames) {
        long count = termSearchService.countTermsBySubsetNames(subsetNames);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/search-by-name")
    public List<TermSearchResultDto> searchByName(@RequestParam(name = "name") String name) {
        TermSearchCriteria criteria = new TermSearchCriteria();
        criteria.setName(name);
        return termSearchService.search(criteria);
    }

    /**
     * Searches for terms suitable for linking, filtered by the provided query string.
     * Accessible only to users with the admin and user role.
     *
     * @param query the search query string to filter terms
     * @return a list of TermLinkDto representing terms matching the query
     */
    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "', '" + SecurityUtils.ROLE_USER + "')")
    @GetMapping("/link-search")
    public List<TermLinkDto> searchTermsForLink(@RequestParam("q") String query) {
        return termService.searchTermsForLink(query);
    }
}
