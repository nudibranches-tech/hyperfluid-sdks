// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="KafkaAccessesApi.ListKafkaServiceAccessesAsync"/>.</summary>
public sealed record KafkaAccessesListKafkaServiceAccessesOptions
{
    /// <summary>
    /// Zero-based page (default 0).
    /// </summary>
    public long? Page { get; init; }

    /// <summary>
    /// Page size, 1 to 200 (default 50).
    /// </summary>
    public long? Limit { get; init; }

    /// <summary>
    /// Case-insensitive match on the access name.
    /// </summary>
    public string? Search { get; init; }

    /// <summary>
    /// Only the accesses of this client.
    /// </summary>
    public Guid? ClientId { get; init; }
}
