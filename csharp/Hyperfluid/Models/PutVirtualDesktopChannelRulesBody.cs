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
/// The body of <c>PUT …/virtual-desktops/channel-rules</c>: the rights the
/// organization allows (grant names) and its limits. Replaces the rule.
/// </summary>
public sealed partial record PutVirtualDesktopChannelRulesBody
{
    /// <summary>The <c>limits</c> property.</summary>
    [JsonPropertyName("limits")]
    public ChannelLimits? Limits { get; init; }

    /// <summary>
    /// The <c>revision</c> of the answer the administrator's form was loaded from.
    /// When the stored rule is no longer that one, nothing is written (<c>409</c>
    /// <c>CHANNEL_RULE_CHANGED</c>).
    /// </summary>
    [JsonPropertyName("revision")]
    public required long Revision { get; init; }

    /// <summary>
    /// Rights to allow; read as names so an unknown one answers
    /// <c>CHANNEL_RULE_INVALID</c>.
    /// </summary>
    [JsonPropertyName("rights")]
    public required IReadOnlyList<ChannelRight> Rights { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PutVirtualDesktopChannelRulesBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Limits, other.Limits)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(Rights, other.Rights)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Limits));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(Rights));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
