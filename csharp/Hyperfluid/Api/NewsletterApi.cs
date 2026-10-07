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

/// <summary>The <c>newsletter</c> operations, as <see cref="IHyperfluidClient.Newsletter"/> exposes them; mock it in tests.</summary>
public interface INewsletterApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    INewsletterApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Render the confirmation page.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Deliberately does **not** opt anyone out. Corporate mail scanners, link
    /// checkers and chat link-preview bots follow every URL in a message before a
    /// human sees it; acting on the GET would unsubscribe people who never clicked.
    /// The page's button issues the POST below.
    /// </para>
    /// <para>
    /// Answers 200 for an unknown token too. Telling a caller whether a token
    /// exists turns this route into an oracle for guessing them, and there is
    /// nothing a real recipient can do with the distinction anyway.
    /// </para>
    /// </remarks>
    /// <param name="token">The <c>token</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<string> RetrieveUnsubscribeAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Record the opt-out.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Serves two callers with one handler: the confirmation form above, and the
    /// mail provider's RFC 8058 one-click POST (body <c>List-Unsubscribe=One-Click</c>,
    /// which needs no parsing — the URL identifies the person, and there is only
    /// one thing to do).
    /// </para>
    /// <para>
    /// Idempotent, and 200 whether or not the token matched: a recipient who
    /// clicks twice, or whose provider POSTs after they already used the link, has
    /// done nothing wrong and should see the same confirmation.
    /// </para>
    /// </remarks>
    /// <param name="token">The <c>token</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<string> UpdateUnsubscribeAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>newsletter</c> operations, returning the status and headers of the response with its body.</summary>
public interface INewsletterApiWithRawResponse
{
    /// <summary><see cref="INewsletterApi.RetrieveUnsubscribeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="token">The <c>token</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<string>> RetrieveUnsubscribeAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="INewsletterApi.UpdateUnsubscribeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="token">The <c>token</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<string>> UpdateUnsubscribeAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>newsletter</c> operations. Get it from <see cref="HyperfluidClient.Newsletter"/>.</summary>
public sealed partial class NewsletterApi : INewsletterApi
{
    internal NewsletterApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="INewsletterApi.WithRawResponse"/>
    public NewsletterApiWithRawResponse WithRawResponse { get; }

    INewsletterApiWithRawResponse INewsletterApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<string> RetrieveUnsubscribeAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveUnsubscribeAsync(token, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<string> UpdateUnsubscribeAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateUnsubscribeAsync(token, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>newsletter</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class NewsletterApiWithRawResponse : INewsletterApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal NewsletterApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<string>> RetrieveUnsubscribeAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(token);

        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/newsletter/unsubscribe/{Uri.EscapeDataString(token)}",
            "newsletter.retrieve_unsubscribe"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendTextAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<string>> UpdateUnsubscribeAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(token);

        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/newsletter/unsubscribe/{Uri.EscapeDataString(token)}",
            "newsletter.update_unsubscribe"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendTextAsync(request, requestOptions, cancellationToken);
    }
}
