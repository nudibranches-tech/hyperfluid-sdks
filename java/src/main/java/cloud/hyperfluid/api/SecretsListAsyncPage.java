// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.ListSecretsResponse;
import cloud.hyperfluid.models.SecretMetadataResponse;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link SecretsAsync#list}: the {@link SecretMetadataResponse} items of one response,
 * and the properties of its body, {@link ListSecretsResponse}.
 */
public final class SecretsListAsyncPage
        extends AsyncPage<SecretsListAsyncPage, SecretMetadataResponse> {
    private final ListSecretsResponse body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public SecretsListAsyncPage(
            ListSecretsResponse body,
            List<SecretMetadataResponse> items,
            Supplier<CompletableFuture<SecretsListAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public ListSecretsResponse body() {
        return body;
    }

    /**
     * Immediate sub-directory names under <code>current_path</code> (single-level listings only).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> commonPrefixes() {
        return body.commonPrefixes();
    }

    /**
     * The prefix the server used to compute this listing (echoed back for the UI).
     *
     * @return the value, never null
     */
    public String currentPath() {
        return body.currentPath();
    }

    /**
     * The {@code secrets} property.
     *
     * @return the value, never null
     */
    public List<SecretMetadataResponse> secrets() {
        return body.secrets();
    }

    /**
     * Total number of secrets matching the filter, ignoring pagination.
     *
     * @return the value, never null
     */
    public Long total() {
        return body.total();
    }

    @Override
    public String toString() {
        return "SecretsListAsyncPage{body=" + body + ", hasNextPage=" + hasNextPage() + "}";
    }
}
