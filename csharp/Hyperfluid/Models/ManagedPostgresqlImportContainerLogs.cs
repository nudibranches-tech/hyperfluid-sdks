// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The log lines of one container of the import pod.
/// </summary>
public sealed partial record ManagedPostgresqlImportContainerLogs
{
    /// <summary>
    /// <c>fetch</c> (download and pre-flight checks) or <c>restore</c> (psql / pg_restore).
    /// </summary>
    [JsonPropertyName("container")]
    public required string Container { get; init; }

    /// <summary>The <c>lines</c> property.</summary>
    [JsonPropertyName("lines")]
    public required IReadOnlyList<string> Lines { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManagedPostgresqlImportContainerLogs? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Container, other.Container)
        && global::Hyperfluid.Equality.Equal(Lines, other.Lines)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Container));
        hash.Add(global::Hyperfluid.Equality.Hash(Lines));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
