// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="ToolServersApi.RetrieveOrganizationMcpGatewayUsageAsync"/>.</summary>
public sealed record ToolServersRetrieveOrganizationMcpGatewayUsageOptions
{
    /// <summary>
    /// RFC 3339. Seven days before <c>to</c> when left out. A period is at most 92 days.
    /// </summary>
    public DateTimeOffset? From { get; init; }

    /// <summary>
    /// RFC 3339, exclusive. Now when left out.
    /// </summary>
    public DateTimeOffset? To { get; init; }

    /// <summary>
    /// Name of a server.
    /// </summary>
    public string? Server { get; init; }

    /// <summary>
    /// Name of a tool.
    /// </summary>
    public string? Tool { get; init; }

    /// <summary>
    /// Id of a caller, as answered.
    /// </summary>
    public Guid? Caller { get; init; }

    /// <summary>The <c>outcome</c> query parameter.</summary>
    public CallOutcome? Outcome { get; init; }
}
