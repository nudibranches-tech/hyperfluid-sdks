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

/// <summary>The <c>access_requests</c> operations, as <see cref="IHyperfluidClient.AccessRequests"/> exposes them; mock it in tests.</summary>
public interface IAccessRequestsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAccessRequestsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>approval_rules</c> operations.</summary>
    IAccessRequestsApprovalRulesApi ApprovalRules { get; }

    /// <summary>The <c>requests</c> operations.</summary>
    IAccessRequestsRequestsApi Requests { get; }
}

/// <summary>The <c>access_requests</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAccessRequestsApiWithRawResponse
{
    /// <summary>The <c>approval_rules</c> operations, returning the status and headers of the response with its body.</summary>
    IAccessRequestsApprovalRulesApiWithRawResponse ApprovalRules { get; }

    /// <summary>The <c>requests</c> operations, returning the status and headers of the response with its body.</summary>
    IAccessRequestsRequestsApiWithRawResponse Requests { get; }
}

/// <summary>The <c>access_requests</c> operations. Get it from <see cref="HyperfluidClient.AccessRequests"/>.</summary>
public sealed partial class AccessRequestsApi : IAccessRequestsApi
{
    internal AccessRequestsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        ApprovalRules = new(transport);
        Requests = new(transport);
    }

    /// <inheritdoc cref="IAccessRequestsApi.WithRawResponse"/>
    public AccessRequestsApiWithRawResponse WithRawResponse { get; }

    IAccessRequestsApiWithRawResponse IAccessRequestsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IAccessRequestsApi.ApprovalRules"/>
    public AccessRequestsApprovalRulesApi ApprovalRules { get; }

    IAccessRequestsApprovalRulesApi IAccessRequestsApi.ApprovalRules => ApprovalRules;

    /// <inheritdoc cref="IAccessRequestsApi.Requests"/>
    public AccessRequestsRequestsApi Requests { get; }

    IAccessRequestsRequestsApi IAccessRequestsApi.Requests => Requests;
}

/// <summary>The <c>access_requests</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AccessRequestsApiWithRawResponse : IAccessRequestsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AccessRequestsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        ApprovalRules = new(transport);
        Requests = new(transport);
    }

    /// <inheritdoc cref="IAccessRequestsApiWithRawResponse.ApprovalRules"/>
    public AccessRequestsApprovalRulesApiWithRawResponse ApprovalRules { get; }

    IAccessRequestsApprovalRulesApiWithRawResponse IAccessRequestsApiWithRawResponse.ApprovalRules => ApprovalRules;

    /// <inheritdoc cref="IAccessRequestsApiWithRawResponse.Requests"/>
    public AccessRequestsRequestsApiWithRawResponse Requests { get; }

    IAccessRequestsRequestsApiWithRawResponse IAccessRequestsApiWithRawResponse.Requests => Requests;
}
