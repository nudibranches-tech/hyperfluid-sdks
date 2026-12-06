// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="AccessRequestsRequestsApi.ListRegisterAsync"/>.</summary>
public sealed record AccessRequestsRequestsListRegisterOptions
{
    /// <summary>
    /// The <c>next_cursor</c> of the previous page.
    /// </summary>
    public string? Cursor { get; init; }

    /// <summary>
    /// Entries per page: 50 by default, 100 at most.
    /// </summary>
    public int? Limit { get; init; }

    /// <summary>
    /// Entries created at or after this time.
    /// </summary>
    public DateTimeOffset? From { get; init; }

    /// <summary>
    /// Entries created at or before this time.
    /// </summary>
    public DateTimeOffset? To { get; init; }

    /// <summary>
    /// Only requests of this kind; leaves out the direct changes.
    /// </summary>
    public RequestKind? Kind { get; init; }

    /// <summary>
    /// Only requests in this state; leaves out the direct changes.
    /// </summary>
    public RequestState? State { get; init; }

    /// <summary>
    /// Only requests, or only the changes made outside a request.
    /// </summary>
    public RegisterRoute? Route { get; init; }
}
