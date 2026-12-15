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

/// <summary>The <c>yggdrasil.releases</c> operations, as <see cref="IYggdrasilApi.Releases"/> exposes them; mock it in tests.</summary>
public interface IYggdrasilReleasesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilReleasesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// A release: its stage, commit, digests, tag, the Changes it carries, its notes, its sign-off and
    /// what it waits for.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="releaseId">The <c>release_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ReleaseView> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Approve, on the release itself, an approval its Production pin asks that the Changes it carries
    /// do not hold (a rule edited since, an approval given on an earlier content): the rule at the
    /// version <c>GET .../rules</c> gave, on its <c>subject_hash</c>, by someone the rule names who wrote none of
    /// what the release carries.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="releaseId">The <c>release_id</c> path parameter.</param>
    /// <param name="approveChangeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ReleaseRules> ApproveAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        ApproveChangeRequest approveChangeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// What the Production pin of a release asks under the catalog's approval rules, against what
    /// Production runs: every approval it needs, the ones neither its Changes nor the release itself
    /// hold (<c>unmet</c>: the pin is refused with <c>rules_not_approved</c> until they are given), the subject an
    /// approval of the release binds to, and the rules the caller may approve on it.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="releaseId">The <c>release_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ReleaseRules> ListRulesAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Sign off the release running on Staging ("Validation"): an approval of layer <c>release</c> on its
    /// <c>content_hash</c> by the product's owner team, while Staging runs it live with its checks recorded,
    /// listing every failing Example it accepts and every Example no check ran.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="releaseId">The <c>release_id</c> path parameter.</param>
    /// <param name="signOffRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ReleaseView> SignOffAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        SignOffRequest signOffRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.releases</c> operations, returning the status and headers of the response with its body.</summary>
public interface IYggdrasilReleasesApiWithRawResponse
{
    /// <summary><see cref="IYggdrasilReleasesApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="releaseId">The <c>release_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ReleaseView>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilReleasesApi.ApproveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="releaseId">The <c>release_id</c> path parameter.</param>
    /// <param name="approveChangeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ReleaseRules>> ApproveAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        ApproveChangeRequest approveChangeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilReleasesApi.ListRulesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="releaseId">The <c>release_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ReleaseRules>> ListRulesAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilReleasesApi.SignOffAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="releaseId">The <c>release_id</c> path parameter.</param>
    /// <param name="signOffRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ReleaseView>> SignOffAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        SignOffRequest signOffRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.releases</c> operations. Get it from <see cref="YggdrasilApi.Releases"/>.</summary>
public sealed partial class YggdrasilReleasesApi : IYggdrasilReleasesApi
{
    internal YggdrasilReleasesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IYggdrasilReleasesApi.WithRawResponse"/>
    public YggdrasilReleasesApiWithRawResponse WithRawResponse { get; }

    IYggdrasilReleasesApiWithRawResponse IYggdrasilReleasesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ReleaseView> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, harborId, releaseId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ReleaseRules> ApproveAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        ApproveChangeRequest approveChangeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ApproveAsync(organizationId, harborId, releaseId, approveChangeRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ReleaseRules> ListRulesAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListRulesAsync(organizationId, harborId, releaseId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ReleaseView> SignOffAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        SignOffRequest signOffRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .SignOffAsync(organizationId, harborId, releaseId, signOffRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>yggdrasil.releases</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class YggdrasilReleasesApiWithRawResponse : IYggdrasilReleasesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal YggdrasilReleasesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ReleaseView>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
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
        var releaseIdSegment = ApiRequest.EncodePathParam(
            "release_id",
            releaseId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/releases/{releaseIdSegment}",
            "yggdrasil_releases.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ReleaseView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ReleaseRules>> ApproveAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        ApproveChangeRequest approveChangeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(approveChangeRequest);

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
        var releaseIdSegment = ApiRequest.EncodePathParam(
            "release_id",
            releaseId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/releases/{releaseIdSegment}/approvals",
            "yggdrasil_releases.approve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(approveChangeRequest, HyperfluidJsonContext.Default.ApproveChangeRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ReleaseRules,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ReleaseRules>> ListRulesAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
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
        var releaseIdSegment = ApiRequest.EncodePathParam(
            "release_id",
            releaseId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/releases/{releaseIdSegment}/rules",
            "yggdrasil_releases.list_rules"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ReleaseRules,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ReleaseView>> SignOffAsync(
        Guid organizationId,
        Guid harborId,
        Guid releaseId,
        SignOffRequest signOffRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(signOffRequest);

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
        var releaseIdSegment = ApiRequest.EncodePathParam(
            "release_id",
            releaseId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/releases/{releaseIdSegment}/sign-off",
            "yggdrasil_releases.sign_off"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(signOffRequest, HyperfluidJsonContext.Default.SignOffRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ReleaseView,
            requestOptions,
            cancellationToken
        );
    }
}
