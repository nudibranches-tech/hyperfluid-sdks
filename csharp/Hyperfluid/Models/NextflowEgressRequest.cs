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
/// Egress an environment's head and tasks are granted **on top of** the fixed
/// platform baseline (DNS, the API server, the object store, the platform
/// pipeline-source list). The baseline is not editable and never appears here.
/// </summary>
public sealed partial record NextflowEgressRequest
{
    /// <summary>
    /// Names of the harbor's egress allow-lists to attach.
    /// </summary>
    [JsonPropertyName("allowlists")]
    public IReadOnlyList<string>? Allowlists { get; init; }

    /// <summary>
    /// Public FQDNs the head and tasks may reach on 443 (<c>example.com</c>,
    /// <c>*.example.org</c>). No IP literals, no bare wildcards.
    /// </summary>
    [JsonPropertyName("fqdns")]
    public IReadOnlyList<string>? Fqdns { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NextflowEgressRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allowlists, other.Allowlists)
        && global::Hyperfluid.Equality.Equal(Fqdns, other.Fqdns)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allowlists));
        hash.Add(global::Hyperfluid.Equality.Hash(Fqdns));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
