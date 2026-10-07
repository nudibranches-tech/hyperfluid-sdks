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
/// Where a <c>ContainerApp</c> serves its Prometheus metrics.
/// </summary>
public sealed partial record ContainerAppMetrics
{
    /// <summary>
    /// HTTP path of the metrics endpoint. Absent means <c>/metrics</c>; the default
    /// is resolved by the operator at reconcile time and never written into the
    /// spec, so it can change without leaving existing apps frozen on the old
    /// value. Must start with <c>/</c> and contain no whitespace.
    /// </summary>
    [JsonPropertyName("path")]
    public string? Path { get; init; }

    /// <summary>
    /// Name of the <c>network.ports</c> entry serving the metrics endpoint
    /// (e.g. <c>metrics</c>). Must be a declared port; the operator resolves it to
    /// the container port number.
    /// </summary>
    [JsonPropertyName("port")]
    public required string Port { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerAppMetrics? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
