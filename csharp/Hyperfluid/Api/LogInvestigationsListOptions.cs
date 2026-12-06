// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="LogInvestigationsApi.ListAsync"/>.</summary>
public sealed record LogInvestigationsListOptions
{
    /// <summary>
    /// <c>container_app</c>, <c>managed_postgresql</c> or <c>organization</c>.
    /// </summary>
    public string? SubjectKind { get; init; }

    /// <summary>The <c>subject_id</c> query parameter.</summary>
    public string? SubjectId { get; init; }

    /// <summary>
    /// At most 20 (the default).
    /// </summary>
    public long? Limit { get; init; }
}
