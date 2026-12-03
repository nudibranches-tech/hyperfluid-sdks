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

/// <summary>The <c>get_signup_page_settings</c> operations, as <see cref="IHyperfluidClient.GetSignupPageSettings"/> exposes them; mock it in tests.</summary>
public interface IGetSignupPageSettingsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IGetSignupPageSettingsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// What the public pages show besides their copy: the partner logos, the
    /// background, how the signup form asks each field with the choices it offers,
    /// and the environment sizes offered.
    /// </summary>
    /// <remarks>
    /// Unauthenticated: an anonymous visitor reads it before any account exists.
    /// It never says which plan backs a size.
    /// </remarks>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PublicSignupPageSettings> ListSignupPageSettingsAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>get_signup_page_settings</c> operations, returning the status and headers of the response with its body.</summary>
public interface IGetSignupPageSettingsApiWithRawResponse
{
    /// <summary><see cref="IGetSignupPageSettingsApi.ListSignupPageSettingsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PublicSignupPageSettings>> ListSignupPageSettingsAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>get_signup_page_settings</c> operations. Get it from <see cref="HyperfluidClient.GetSignupPageSettings"/>.</summary>
public sealed partial class GetSignupPageSettingsApi : IGetSignupPageSettingsApi
{
    internal GetSignupPageSettingsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IGetSignupPageSettingsApi.WithRawResponse"/>
    public GetSignupPageSettingsApiWithRawResponse WithRawResponse { get; }

    IGetSignupPageSettingsApiWithRawResponse IGetSignupPageSettingsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<PublicSignupPageSettings> ListSignupPageSettingsAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListSignupPageSettingsAsync(requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>get_signup_page_settings</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class GetSignupPageSettingsApiWithRawResponse : IGetSignupPageSettingsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal GetSignupPageSettingsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PublicSignupPageSettings>> ListSignupPageSettingsAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(
            HttpMethod.Get,
            "/api/v1/signup-page-settings",
            "get_signup_page_settings.list_signup_page_settings"
        );
        request.Security = [];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PublicSignupPageSettings,
            requestOptions,
            cancellationToken
        );
    }
}
