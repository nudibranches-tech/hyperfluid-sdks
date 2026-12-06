// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="LlmTokenBudgetsBudgetsApi.ListSlotsAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record LlmTokenBudgetsBudgetsListSlotsOptions
{
    /// <summary>
    /// Start of the window, RFC 3339 (inclusive).
    /// </summary>
    public required DateTimeOffset From { get; init; }

    /// <summary>
    /// End of the window, RFC 3339 (exclusive), after <c>from</c> and at most 31
    /// days later.
    /// </summary>
    public required DateTimeOffset To { get; init; }

    /// <summary>
    /// Only this scope (<c>api_key</c>, <c>environment_model</c>, <c>environment</c>,
    /// <c>model</c>, <c>organization</c>).
    /// </summary>
    public string? Scope { get; init; }
}
