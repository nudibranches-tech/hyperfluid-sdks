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

/// <summary>The <c>terraform_registry</c> operations, as <see cref="IHyperfluidClient.TerraformRegistry"/> exposes them; mock it in tests.</summary>
public interface ITerraformRegistryApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ITerraformRegistryApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /v1/providers/{namespace}/{provider_type}/versions</c>.</summary>
    /// <param name="namespace">The <c>namespace</c> path parameter.</param>
    /// <param name="providerType">The <c>provider_type</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VersionsResponse> ListProviderVersionsAsync(
        string @namespace,
        string providerType,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>terraform_registry</c> operations, returning the status and headers of the response with its body.</summary>
public interface ITerraformRegistryApiWithRawResponse
{
    /// <summary><see cref="ITerraformRegistryApi.ListProviderVersionsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="namespace">The <c>namespace</c> path parameter.</param>
    /// <param name="providerType">The <c>provider_type</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VersionsResponse>> ListProviderVersionsAsync(
        string @namespace,
        string providerType,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>terraform_registry</c> operations. Get it from <see cref="HyperfluidClient.TerraformRegistry"/>.</summary>
public sealed partial class TerraformRegistryApi : ITerraformRegistryApi
{
    internal TerraformRegistryApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ITerraformRegistryApi.WithRawResponse"/>
    public TerraformRegistryApiWithRawResponse WithRawResponse { get; }

    ITerraformRegistryApiWithRawResponse ITerraformRegistryApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<VersionsResponse> ListProviderVersionsAsync(
        string @namespace,
        string providerType,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListProviderVersionsAsync(@namespace, providerType, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>terraform_registry</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class TerraformRegistryApiWithRawResponse : ITerraformRegistryApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal TerraformRegistryApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VersionsResponse>> ListProviderVersionsAsync(
        string @namespace,
        string providerType,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(@namespace);
        ArgumentException.ThrowIfNullOrEmpty(providerType);

        var request = new ApiRequest(
            HttpMethod.Get,
            $"/v1/providers/{Uri.EscapeDataString(@namespace)}/{Uri.EscapeDataString(providerType)}/versions",
            "terraform_registry.list_provider_versions"
        );
        request.Security = [];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VersionsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
