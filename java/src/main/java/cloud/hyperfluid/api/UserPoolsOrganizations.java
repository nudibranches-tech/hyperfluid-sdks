// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CustomerOrganization;
import cloud.hyperfluid.models.CustomerOrganizationUpdate;
import cloud.hyperfluid.models.OrganizationConnectionSpec;
import cloud.hyperfluid.models.OrganizationCreate;
import cloud.hyperfluid.models.PageCustomerOrganization;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code user_pools.organizations} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class UserPoolsOrganizations {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final UserPoolsOrganizationsInvitations invitations;

    private final UserPoolsOrganizationsMembers members;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public UserPoolsOrganizations(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.invitations = new UserPoolsOrganizationsInvitations(client);

        this.members = new UserPoolsOrganizationsMembers(client);
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * The {@code invitations} operations.
     *
     * @return the operations
     */
    public UserPoolsOrganizationsInvitations invitations() {
        return invitations;
    }

    /**
     * The {@code members} operations.
     *
     * @return the operations
     */
    public UserPoolsOrganizationsMembers members() {
        return members;
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @return the response body
     */
    public PageCustomerOrganization list(
            final UUID organizationId, final UUID harborId, final String poolName) {
        return list(
                organizationId,
                harborId,
                poolName,
                UserPoolsOrganizationsListOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public PageCustomerOrganization list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolsOrganizationsListOptions options) {
        return list(organizationId, harborId, poolName, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PageCustomerOrganization list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final RequestOptions requestOptions) {
        return list(
                organizationId,
                harborId,
                poolName,
                UserPoolsOrganizationsListOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PageCustomerOrganization list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolsOrganizationsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, poolName, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PageCustomerOrganization> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolsOrganizationsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("organizations");
        String value1 = options.search().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("search", value1);
        }
        Integer value2 = options.first().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("first", Utils.serializeQueryParam(value2));
        }
        Integer value3 = options.max().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("max", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(PageCustomerOrganization.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param organizationCreate the request body
     * @return the response body
     */
    public CustomerOrganization create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final OrganizationCreate organizationCreate) {
        return create(
                organizationId, harborId, poolName, organizationCreate, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param organizationCreate the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomerOrganization create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final OrganizationCreate organizationCreate,
            final RequestOptions requestOptions) {
        return exchangeCreate(
                        organizationId, harborId, poolName, organizationCreate, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CustomerOrganization> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final OrganizationCreate organizationCreate,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(organizationCreate, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("organizations")
                        .build();
        return client.call("POST", url)
                .json(organizationCreate)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CustomerOrganization.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @return the response body
     */
    public CustomerOrganization retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId) {
        return retrieve(organizationId, harborId, poolName, orgId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomerOrganization retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, poolName, orgId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CustomerOrganization> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(orgId, "org_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("organizations")
                        .addPathSegment(Utils.pathSegment("org_id", orgId))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CustomerOrganization.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId) {
        delete(organizationId, harborId, poolName, orgId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, poolName, orgId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(orgId, "org_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("organizations")
                        .addPathSegment(Utils.pathSegment("org_id", orgId))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param customerOrganizationUpdate the request body
     * @return the response body
     */
    public CustomerOrganization update(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final CustomerOrganizationUpdate customerOrganizationUpdate) {
        return update(
                organizationId,
                harborId,
                poolName,
                orgId,
                customerOrganizationUpdate,
                RequestOptions.none());
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param customerOrganizationUpdate the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomerOrganization update(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final CustomerOrganizationUpdate customerOrganizationUpdate,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId,
                        harborId,
                        poolName,
                        orgId,
                        customerOrganizationUpdate,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CustomerOrganization> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final CustomerOrganizationUpdate customerOrganizationUpdate,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(customerOrganizationUpdate, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("organizations")
                        .addPathSegment(Utils.pathSegment("org_id", orgId))
                        .build();
        return client.call("PATCH", url)
                .json(customerOrganizationUpdate)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CustomerOrganization.class);
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param organizationConnectionSpec the request body
     * @return the response body
     */
    public CustomerOrganization updateConnection(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final OrganizationConnectionSpec organizationConnectionSpec) {
        return updateConnection(
                organizationId,
                harborId,
                poolName,
                orgId,
                organizationConnectionSpec,
                RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param organizationConnectionSpec the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomerOrganization updateConnection(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final OrganizationConnectionSpec organizationConnectionSpec,
            final RequestOptions requestOptions) {
        return exchangeUpdateConnection(
                        organizationId,
                        harborId,
                        poolName,
                        orgId,
                        organizationConnectionSpec,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CustomerOrganization> exchangeUpdateConnection(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final OrganizationConnectionSpec organizationConnectionSpec,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(organizationConnectionSpec, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("organizations")
                        .addPathSegment(Utils.pathSegment("org_id", orgId))
                        .addPathSegments("connection")
                        .build();
        return client.call("PUT", url)
                .json(organizationConnectionSpec)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CustomerOrganization.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @return the response body
     */
    public CustomerOrganization deleteConnection(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId) {
        return deleteConnection(organizationId, harborId, poolName, orgId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomerOrganization deleteConnection(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        return exchangeDeleteConnection(organizationId, harborId, poolName, orgId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CustomerOrganization> exchangeDeleteConnection(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(orgId, "org_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("organizations")
                        .addPathSegment(Utils.pathSegment("org_id", orgId))
                        .addPathSegments("connection")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CustomerOrganization.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param domain the {@code domain} path parameter
     * @return the response body
     */
    public CustomerOrganization verifyDomain(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String domain) {
        return verifyDomain(
                organizationId, harborId, poolName, orgId, domain, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param domain the {@code domain} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomerOrganization verifyDomain(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String domain,
            final RequestOptions requestOptions) {
        return exchangeVerifyDomain(
                        organizationId, harborId, poolName, orgId, domain, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CustomerOrganization> exchangeVerifyDomain(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String domain,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(domain, "domain");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("organizations")
                        .addPathSegment(Utils.pathSegment("org_id", orgId))
                        .addPathSegments("domains")
                        .addPathSegment(Utils.pathSegment("domain", domain))
                        .addPathSegments("verify")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(CustomerOrganization.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code invitations} operations.
         *
         * @return the operations
         */
        public UserPoolsOrganizationsInvitations.WithRawResponse invitations() {
            return UserPoolsOrganizations.this.invitations.withRawResponse();
        }

        /**
         * The {@code members} operations.
         *
         * @return the operations
         */
        public UserPoolsOrganizationsMembers.WithRawResponse members() {
            return UserPoolsOrganizations.this.members.withRawResponse();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PageCustomerOrganization> list(
                final UUID organizationId, final UUID harborId, final String poolName) {
            return list(
                    organizationId,
                    harborId,
                    poolName,
                    UserPoolsOrganizationsListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<PageCustomerOrganization> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserPoolsOrganizationsListOptions options) {
            return list(organizationId, harborId, poolName, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PageCustomerOrganization> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final RequestOptions requestOptions) {
            return list(
                    organizationId,
                    harborId,
                    poolName,
                    UserPoolsOrganizationsListOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PageCustomerOrganization> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserPoolsOrganizationsListOptions options,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizations.this
                    .exchangeList(organizationId, harborId, poolName, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param organizationCreate the request body
         * @return the status, headers and body
         */
        public ApiResponse<CustomerOrganization> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final OrganizationCreate organizationCreate) {
            return create(
                    organizationId, harborId, poolName, organizationCreate, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param organizationCreate the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomerOrganization> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final OrganizationCreate organizationCreate,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizations.this
                    .exchangeCreate(
                            organizationId, harborId, poolName, organizationCreate, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CustomerOrganization> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId) {
            return retrieve(organizationId, harborId, poolName, orgId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomerOrganization> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizations.this
                    .exchangeRetrieve(organizationId, harborId, poolName, orgId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId) {
            return delete(organizationId, harborId, poolName, orgId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizations.this
                    .exchangeDelete(organizationId, harborId, poolName, orgId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param customerOrganizationUpdate the request body
         * @return the status, headers and body
         */
        public ApiResponse<CustomerOrganization> update(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final CustomerOrganizationUpdate customerOrganizationUpdate) {
            return update(
                    organizationId,
                    harborId,
                    poolName,
                    orgId,
                    customerOrganizationUpdate,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param customerOrganizationUpdate the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomerOrganization> update(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final CustomerOrganizationUpdate customerOrganizationUpdate,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizations.this
                    .exchangeUpdate(
                            organizationId,
                            harborId,
                            poolName,
                            orgId,
                            customerOrganizationUpdate,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param organizationConnectionSpec the request body
         * @return the status, headers and body
         */
        public ApiResponse<CustomerOrganization> updateConnection(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final OrganizationConnectionSpec organizationConnectionSpec) {
            return updateConnection(
                    organizationId,
                    harborId,
                    poolName,
                    orgId,
                    organizationConnectionSpec,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param organizationConnectionSpec the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomerOrganization> updateConnection(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final OrganizationConnectionSpec organizationConnectionSpec,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizations.this
                    .exchangeUpdateConnection(
                            organizationId,
                            harborId,
                            poolName,
                            orgId,
                            organizationConnectionSpec,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CustomerOrganization> deleteConnection(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId) {
            return deleteConnection(
                    organizationId, harborId, poolName, orgId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomerOrganization> deleteConnection(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizations.this
                    .exchangeDeleteConnection(
                            organizationId, harborId, poolName, orgId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param domain the {@code domain} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CustomerOrganization> verifyDomain(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String domain) {
            return verifyDomain(
                    organizationId, harborId, poolName, orgId, domain, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param domain the {@code domain} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomerOrganization> verifyDomain(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String domain,
                final RequestOptions requestOptions) {
            return UserPoolsOrganizations.this
                    .exchangeVerifyDomain(
                            organizationId, harborId, poolName, orgId, domain, requestOptions)
                    .sendRaw();
        }
    }
}
