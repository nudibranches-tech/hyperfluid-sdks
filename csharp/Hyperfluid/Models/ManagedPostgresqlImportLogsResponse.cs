// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ManagedPostgresqlImportLogsResponse</c> object.</summary>
public sealed partial record ManagedPostgresqlImportLogsResponse
{
    /// <summary>
    /// <c>fetch</c> first, then <c>restore</c>.
    /// </summary>
    [JsonPropertyName("containers")]
    public required IReadOnlyList<ManagedPostgresqlImportContainerLogs> Containers { get; init; }

    /// <summary>
    /// The import pod, absent while the Job has no pod or once it was reaped.
    /// </summary>
    [JsonPropertyName("pod_name")]
    public string? PodName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManagedPostgresqlImportLogsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Containers, other.Containers)
        && global::Hyperfluid.Equality.Equal(PodName, other.PodName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Containers));
        hash.Add(global::Hyperfluid.Equality.Hash(PodName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
