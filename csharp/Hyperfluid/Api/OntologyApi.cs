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

/// <summary>The <c>ontology</c> operations, as <see cref="IHyperfluidClient.Ontology"/> exposes them; mock it in tests.</summary>
public interface IOntologyApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IOntologyApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>action_types</c> operations.</summary>
    IOntologyActionTypesApi ActionTypes { get; }

    /// <summary>The <c>link_types</c> operations.</summary>
    IOntologyLinkTypesApi LinkTypes { get; }

    /// <summary>The <c>object_types</c> operations.</summary>
    IOntologyObjectTypesApi ObjectTypes { get; }

    /// <summary>The <c>properties</c> operations.</summary>
    IOntologyPropertiesApi Properties { get; }

    /// <summary>
    /// One-click persist of a reviewed (possibly user-edited) proposal. Not
    /// idempotent in the HTTP sense but idempotent-*ish* in effect: object types
    /// and link types that already exist (by <c>api_name</c>) are skipped rather than
    /// erroring, so re-submitting after editing only creates what's missing.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="applyOntologyProposalRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AppliedProposal> ApplyAsync(
        Guid organizationId,
        ApplyOntologyProposalRequest applyOntologyProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Natural-language Q&amp;A over the org's semantic model. Grounds the LLM on the
    /// ontology DEFINITIONS only (object types, properties, links, actions — pure
    /// console-DB metadata, no Trino), so it answers "how do X and Y relate?" /
    /// "what can I do to Z?" and returns validated <c>api_name</c> pointers the UI turns
    /// into one-click chips. Invented suggestions are dropped server-side.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="assistantRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AssistantAnswer> AssistantAsync(
        Guid organizationId,
        AssistantRequest assistantRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Data Dock schema in, semantic-model proposal out. The schema is fetched
    /// through <c>tiny_query_service.get_schema</c> with the caller's own JWT —
    /// EXACTLY the grounding call <c>generate_dashboard_widgets</c> makes — so
    /// generation can never see more of the dock than the caller is themselves
    /// authorized to query.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="generateOntologyRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OntologyProposal> GenerateAsync(
        Guid organizationId,
        GenerateOntologyRequest generateOntologyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ontology</c> operations, returning the status and headers of the response with its body.</summary>
public interface IOntologyApiWithRawResponse
{
    /// <summary>The <c>action_types</c> operations, returning the status and headers of the response with its body.</summary>
    IOntologyActionTypesApiWithRawResponse ActionTypes { get; }

    /// <summary>The <c>link_types</c> operations, returning the status and headers of the response with its body.</summary>
    IOntologyLinkTypesApiWithRawResponse LinkTypes { get; }

    /// <summary>The <c>object_types</c> operations, returning the status and headers of the response with its body.</summary>
    IOntologyObjectTypesApiWithRawResponse ObjectTypes { get; }

    /// <summary>The <c>properties</c> operations, returning the status and headers of the response with its body.</summary>
    IOntologyPropertiesApiWithRawResponse Properties { get; }

    /// <summary><see cref="IOntologyApi.ApplyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="applyOntologyProposalRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AppliedProposal>> ApplyAsync(
        Guid organizationId,
        ApplyOntologyProposalRequest applyOntologyProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.AssistantAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="assistantRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AssistantAnswer>> AssistantAsync(
        Guid organizationId,
        AssistantRequest assistantRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.GenerateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="generateOntologyRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OntologyProposal>> GenerateAsync(
        Guid organizationId,
        GenerateOntologyRequest generateOntologyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ontology</c> operations. Get it from <see cref="HyperfluidClient.Ontology"/>.</summary>
public sealed partial class OntologyApi : IOntologyApi
{
    internal OntologyApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        ActionTypes = new(transport);
        LinkTypes = new(transport);
        ObjectTypes = new(transport);
        Properties = new(transport);
    }

    /// <inheritdoc cref="IOntologyApi.WithRawResponse"/>
    public OntologyApiWithRawResponse WithRawResponse { get; }

    IOntologyApiWithRawResponse IOntologyApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IOntologyApi.ActionTypes"/>
    public OntologyActionTypesApi ActionTypes { get; }

    IOntologyActionTypesApi IOntologyApi.ActionTypes => ActionTypes;

    /// <inheritdoc cref="IOntologyApi.LinkTypes"/>
    public OntologyLinkTypesApi LinkTypes { get; }

    IOntologyLinkTypesApi IOntologyApi.LinkTypes => LinkTypes;

    /// <inheritdoc cref="IOntologyApi.ObjectTypes"/>
    public OntologyObjectTypesApi ObjectTypes { get; }

    IOntologyObjectTypesApi IOntologyApi.ObjectTypes => ObjectTypes;

    /// <inheritdoc cref="IOntologyApi.Properties"/>
    public OntologyPropertiesApi Properties { get; }

    IOntologyPropertiesApi IOntologyApi.Properties => Properties;

    /// <inheritdoc/>
    public async Task<AppliedProposal> ApplyAsync(
        Guid organizationId,
        ApplyOntologyProposalRequest applyOntologyProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ApplyAsync(organizationId, applyOntologyProposalRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AssistantAnswer> AssistantAsync(
        Guid organizationId,
        AssistantRequest assistantRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .AssistantAsync(organizationId, assistantRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<OntologyProposal> GenerateAsync(
        Guid organizationId,
        GenerateOntologyRequest generateOntologyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .GenerateAsync(organizationId, generateOntologyRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>ontology</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class OntologyApiWithRawResponse : IOntologyApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal OntologyApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        ActionTypes = new(transport);
        LinkTypes = new(transport);
        ObjectTypes = new(transport);
        Properties = new(transport);
    }

    /// <inheritdoc cref="IOntologyApiWithRawResponse.ActionTypes"/>
    public OntologyActionTypesApiWithRawResponse ActionTypes { get; }

    IOntologyActionTypesApiWithRawResponse IOntologyApiWithRawResponse.ActionTypes => ActionTypes;

    /// <inheritdoc cref="IOntologyApiWithRawResponse.LinkTypes"/>
    public OntologyLinkTypesApiWithRawResponse LinkTypes { get; }

    IOntologyLinkTypesApiWithRawResponse IOntologyApiWithRawResponse.LinkTypes => LinkTypes;

    /// <inheritdoc cref="IOntologyApiWithRawResponse.ObjectTypes"/>
    public OntologyObjectTypesApiWithRawResponse ObjectTypes { get; }

    IOntologyObjectTypesApiWithRawResponse IOntologyApiWithRawResponse.ObjectTypes => ObjectTypes;

    /// <inheritdoc cref="IOntologyApiWithRawResponse.Properties"/>
    public OntologyPropertiesApiWithRawResponse Properties { get; }

    IOntologyPropertiesApiWithRawResponse IOntologyApiWithRawResponse.Properties => Properties;

    /// <inheritdoc/>
    public Task<ApiResponse<AppliedProposal>> ApplyAsync(
        Guid organizationId,
        ApplyOntologyProposalRequest applyOntologyProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(applyOntologyProposalRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/apply",
            "ontology.apply"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(applyOntologyProposalRequest, HyperfluidJsonContext.Default.ApplyOntologyProposalRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AppliedProposal,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AssistantAnswer>> AssistantAsync(
        Guid organizationId,
        AssistantRequest assistantRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(assistantRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/assistant",
            "ontology.assistant"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(assistantRequest, HyperfluidJsonContext.Default.AssistantRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AssistantAnswer,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OntologyProposal>> GenerateAsync(
        Guid organizationId,
        GenerateOntologyRequest generateOntologyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(generateOntologyRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/generate",
            "ontology.generate"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(generateOntologyRequest, HyperfluidJsonContext.Default.GenerateOntologyRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OntologyProposal,
            requestOptions,
            cancellationToken
        );
    }
}
