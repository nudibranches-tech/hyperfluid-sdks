// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization.Metadata;
using System.Threading;
using System.Threading.Tasks;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>The <c>yggdrasil.products.environments</c> operations, as <see cref="IYggdrasilProductsApi.Environments"/> exposes them; mock it in tests.</summary>
public interface IYggdrasilProductsEnvironmentsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilProductsEnvironmentsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Staging and Production: their harbor, the pinned release and what the live
    /// app says about it (read with the caller's own container-app rights).
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<EnvironmentView>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsEnvironmentsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Every move of Staging and Production, newest first: the release put there, the one it
    /// replaced, who moved it, why on a Return, and what the move did to the data.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<DeploymentEvent>> ListHistoryAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Set the value of a <c>secret</c> resource in an environment: Staging's, Production's, or the one
    /// every Preview of the product shares (draft code never reads a Staging or Production value).
    /// Yggdrasil makes the Secret Manager entry (<c>ygg/&lt;product&gt;/&lt;prod|stg|preview&gt;/&lt;resource id&gt;</c>)
    /// empty and never writes it afterwards: only this call or the Secret Manager does. The value is
    /// never returned by any route nor logged. The apps that read it wait until it holds one, then go
    /// on at their place's next tick. The caller needs the right to pin the environment (the
    /// Previews': Staging's) and their own Secret Manager rights on the entry.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="environment">The <c>environment</c> path parameter.</param>
    /// <param name="resourceId">The <c>resource_id</c> path parameter.</param>
    /// <param name="setSecretValueRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UpdateSecretAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SecretEnvironment environment,
        string resourceId,
        SetSecretValueRequest setSecretValueRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Delete the databases, buckets and secrets a decommissioned environment kept, as the caller (a
    /// person of the owner team, with their own delete rights on each). Refused while a final backup
    /// has not completed. No second person approves it. The caller types <c>&lt;product slug&gt;/&lt;environment&gt;</c>.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="kind">The <c>kind</c> path parameter.</param>
    /// <param name="confirmRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EnvironmentView> DataDeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        EnvironmentKind kind,
        ConfirmRequest confirmRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Decommission Staging or Production: its apps and jobs are removed, a final backup of each of
    /// its databases is asked of the platform, and its databases, buckets and secrets are kept,
    /// detached, until "Delete data". The caller needs the right to pin the environment and types
    /// <c>&lt;product slug&gt;/&lt;environment&gt;</c>. On an environment already decommissioned, the final backups
    /// that never started or failed are asked again. A new pin onto it takes its data back.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="kind">The <c>kind</c> path parameter.</param>
    /// <param name="confirmRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EnvironmentView> DecommissionAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        EnvironmentKind kind,
        ConfirmRequest confirmRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Run a Release in an environment. The caller needs the container-app right
    /// on the harbor (create) or on the app itself (update). Production also needs
    /// the release live in Staging and a release review by someone of the technical
    /// team who wrote none of it. Returning is pinning an earlier release.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="kind">The <c>kind</c> path parameter.</param>
    /// <param name="pinRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EnvironmentView> PinAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        EnvironmentKind kind,
        PinRequest pinRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.products.environments</c> operations, returning the status and headers of the response with its body.</summary>
public interface IYggdrasilProductsEnvironmentsApiWithRawResponse
{
    /// <summary><see cref="IYggdrasilProductsEnvironmentsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<EnvironmentView>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsEnvironmentsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsEnvironmentsApi.ListHistoryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<DeploymentEvent>>> ListHistoryAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsEnvironmentsApi.UpdateSecretAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="environment">The <c>environment</c> path parameter.</param>
    /// <param name="resourceId">The <c>resource_id</c> path parameter.</param>
    /// <param name="setSecretValueRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateSecretAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SecretEnvironment environment,
        string resourceId,
        SetSecretValueRequest setSecretValueRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsEnvironmentsApi.DataDeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="kind">The <c>kind</c> path parameter.</param>
    /// <param name="confirmRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EnvironmentView>> DataDeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        EnvironmentKind kind,
        ConfirmRequest confirmRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsEnvironmentsApi.DecommissionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="kind">The <c>kind</c> path parameter.</param>
    /// <param name="confirmRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EnvironmentView>> DecommissionAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        EnvironmentKind kind,
        ConfirmRequest confirmRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsEnvironmentsApi.PinAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="kind">The <c>kind</c> path parameter.</param>
    /// <param name="pinRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EnvironmentView>> PinAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        EnvironmentKind kind,
        PinRequest pinRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.products.environments</c> operations. Get it from <see cref="YggdrasilProductsApi.Environments"/>.</summary>
public sealed partial class YggdrasilProductsEnvironmentsApi : IYggdrasilProductsEnvironmentsApi
{
    internal YggdrasilProductsEnvironmentsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IYggdrasilProductsEnvironmentsApi.WithRawResponse"/>
    public YggdrasilProductsEnvironmentsApiWithRawResponse WithRawResponse { get; }

    IYggdrasilProductsEnvironmentsApiWithRawResponse IYggdrasilProductsEnvironmentsApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<EnvironmentView>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsEnvironmentsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, productId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<DeploymentEvent>> ListHistoryAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListHistoryAsync(organizationId, harborId, productId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task UpdateSecretAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SecretEnvironment environment,
        string resourceId,
        SetSecretValueRequest setSecretValueRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.UpdateSecretAsync(
            organizationId,
            harborId,
            productId,
            environment,
            resourceId,
            setSecretValueRequest,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<EnvironmentView> DataDeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        EnvironmentKind kind,
        ConfirmRequest confirmRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DataDeleteAsync(
                organizationId,
                harborId,
                productId,
                kind,
                confirmRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EnvironmentView> DecommissionAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        EnvironmentKind kind,
        ConfirmRequest confirmRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DecommissionAsync(
                organizationId,
                harborId,
                productId,
                kind,
                confirmRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EnvironmentView> PinAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        EnvironmentKind kind,
        PinRequest pinRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .PinAsync(organizationId, harborId, productId, kind, pinRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>yggdrasil.products.environments</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class YggdrasilProductsEnvironmentsApiWithRawResponse : IYggdrasilProductsEnvironmentsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal YggdrasilProductsEnvironmentsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<EnvironmentView>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsEnvironmentsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/environments",
            "yggdrasil_products_environments.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("release_id", options?.ReleaseId);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListEnvironmentView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<DeploymentEvent>>> ListHistoryAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/environments/history",
            "yggdrasil_products_environments.list_history"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListDeploymentEvent,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> UpdateSecretAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SecretEnvironment environment,
        string resourceId,
        SetSecretValueRequest setSecretValueRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(resourceId);
        ArgumentNullException.ThrowIfNull(setSecretValueRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var environmentSegment = ApiRequest.EncodePathParam(
            "environment",
            environment,
            HyperfluidJsonContext.Default.SecretEnvironment,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/environments/{environmentSegment}/secrets/{Uri.EscapeDataString(resourceId)}",
            "yggdrasil_products_environments.update_secret"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(setSecretValueRequest, HyperfluidJsonContext.Default.SetSecretValueRequest);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EnvironmentView>> DataDeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        EnvironmentKind kind,
        ConfirmRequest confirmRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(confirmRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var kindSegment = ApiRequest.EncodePathParam(
            "kind",
            kind,
            HyperfluidJsonContext.Default.EnvironmentKind,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/environments/{kindSegment}/data/delete",
            "yggdrasil_products_environments.data_delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(confirmRequest, HyperfluidJsonContext.Default.ConfirmRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EnvironmentView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EnvironmentView>> DecommissionAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        EnvironmentKind kind,
        ConfirmRequest confirmRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(confirmRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var kindSegment = ApiRequest.EncodePathParam(
            "kind",
            kind,
            HyperfluidJsonContext.Default.EnvironmentKind,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/environments/{kindSegment}/decommission",
            "yggdrasil_products_environments.decommission"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(confirmRequest, HyperfluidJsonContext.Default.ConfirmRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EnvironmentView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EnvironmentView>> PinAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        EnvironmentKind kind,
        PinRequest pinRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(pinRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var kindSegment = ApiRequest.EncodePathParam(
            "kind",
            kind,
            HyperfluidJsonContext.Default.EnvironmentKind,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/environments/{kindSegment}/pin",
            "yggdrasil_products_environments.pin"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(pinRequest, HyperfluidJsonContext.Default.PinRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EnvironmentView,
            requestOptions,
            cancellationToken
        );
    }
}
