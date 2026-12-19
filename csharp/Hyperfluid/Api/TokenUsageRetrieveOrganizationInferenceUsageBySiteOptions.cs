// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="TokenUsageApi.RetrieveOrganizationInferenceUsageBySiteAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record TokenUsageRetrieveOrganizationInferenceUsageBySiteOptions
{
    /// <summary>
    /// Start of the window, RFC 3339.
    /// </summary>
    public required DateTimeOffset From { get; init; }

    /// <summary>
    /// End of the window (exclusive), RFC 3339, after <c>from</c>.
    /// </summary>
    public required DateTimeOffset To { get; init; }
}
