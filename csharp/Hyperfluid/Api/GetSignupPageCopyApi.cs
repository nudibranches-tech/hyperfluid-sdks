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

/// <summary>The <c>get_signup_page_copy</c> operations, as <see cref="IHyperfluidClient.GetSignupPageCopy"/> exposes them; mock it in tests.</summary>
public interface IGetSignupPageCopyApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IGetSignupPageCopyApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The platform's copy overrides for the public pages, shaped as i18next
    /// resource bundles the SPA merges over its own.
    /// </summary>
    /// <remarks>
    /// Unauthenticated by construction: this is what an anonymous visitor reads
    /// before any account exists. It returns nothing but copy a platform admin
    /// deliberately published, and an empty object on a deployment that never
    /// customised it — in which case the pages render the wording shipped in the
    /// bundle, which is also what happens if this call fails.
    /// </remarks>
    /// <param name="locale">The <c>locale</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PublicSignupPageCopy> RetrieveSignupPageCopyAsync(
        string locale,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>get_signup_page_copy</c> operations, returning the status and headers of the response with its body.</summary>
public interface IGetSignupPageCopyApiWithRawResponse
{
    /// <summary><see cref="IGetSignupPageCopyApi.RetrieveSignupPageCopyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="locale">The <c>locale</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PublicSignupPageCopy>> RetrieveSignupPageCopyAsync(
        string locale,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>get_signup_page_copy</c> operations. Get it from <see cref="HyperfluidClient.GetSignupPageCopy"/>.</summary>
public sealed partial class GetSignupPageCopyApi : IGetSignupPageCopyApi
{
    internal GetSignupPageCopyApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IGetSignupPageCopyApi.WithRawResponse"/>
    public GetSignupPageCopyApiWithRawResponse WithRawResponse { get; }

    IGetSignupPageCopyApiWithRawResponse IGetSignupPageCopyApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<PublicSignupPageCopy> RetrieveSignupPageCopyAsync(
        string locale,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveSignupPageCopyAsync(locale, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>get_signup_page_copy</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class GetSignupPageCopyApiWithRawResponse : IGetSignupPageCopyApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal GetSignupPageCopyApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PublicSignupPageCopy>> RetrieveSignupPageCopyAsync(
        string locale,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(locale);

        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/signup-page-copy/{Uri.EscapeDataString(locale)}",
            "get_signup_page_copy.retrieve_signup_page_copy"
        );
        request.Security = [];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PublicSignupPageCopy,
            requestOptions,
            cancellationToken
        );
    }
}
