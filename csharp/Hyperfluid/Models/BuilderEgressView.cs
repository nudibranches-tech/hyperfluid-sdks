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
/// The product-allowed hosts and who may change them.
/// </summary>
public sealed partial record BuilderEgressView
{
    /// <summary>
    /// The hosts the product's architect allowed for its Builder sessions, oldest first. The
    /// template's own hosts (<c>egress</c> in <c>yggdrasil.yaml</c>) come on top of them.
    /// </summary>
    [JsonPropertyName("allowed")]
    public required IReadOnlyList<string> Allowed { get; init; }

    /// <summary>
    /// After a change: how many Builder profiles of the product took it at once (1, or 0 when the
    /// product has none yet: its next run writes it).
    /// </summary>
    [JsonPropertyName("applied")]
    public int? Applied { get; init; }

    /// <summary>The <c>decided_by</c> property.</summary>
    [JsonPropertyName("decided_by")]
    public Team? DecidedBy { get; init; }

    /// <summary>
    /// The caller is in the team that decides: they may allow a host.
    /// </summary>
    [JsonPropertyName("may_allow")]
    public required bool MayAllow { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BuilderEgressView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allowed, other.Allowed)
        && global::Hyperfluid.Equality.Equal(Applied, other.Applied)
        && global::Hyperfluid.Equality.Equal(DecidedBy, other.DecidedBy)
        && global::Hyperfluid.Equality.Equal(MayAllow, other.MayAllow)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allowed));
        hash.Add(global::Hyperfluid.Equality.Hash(Applied));
        hash.Add(global::Hyperfluid.Equality.Hash(DecidedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(MayAllow));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
