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
/// The answer of <c>GET</c> and <c>PUT …/virtual-desktops/channel-rules</c>.
/// </summary>
public sealed partial record VirtualDesktopChannelRulesResponse
{
    /// <summary>The <c>ceiling</c> property.</summary>
    [JsonPropertyName("ceiling")]
    public required ChannelCeilingView Ceiling { get; init; }

    /// <summary>The <c>effective</c> property.</summary>
    [JsonPropertyName("effective")]
    public required EffectiveChannelsView Effective { get; init; }

    /// <summary>
    /// The stored rule's revision, which grows with every change: a <c>PUT</c>
    /// sends back the one its form was loaded from. 0 when the organization
    /// has no stored rule.
    /// </summary>
    [JsonPropertyName("revision")]
    public required long Revision { get; init; }

    /// <summary>The <c>rule</c> property.</summary>
    [JsonPropertyName("rule")]
    public required ChannelRuleView Rule { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public DateTimeOffset? UpdatedAt { get; init; }

    /// <summary>
    /// <c>user:&lt;uuid&gt;</c> or <c>service_account:&lt;uuid&gt;</c>. Only for a caller with
    /// <c>organization:update</c>.
    /// </summary>
    [JsonPropertyName("updated_by")]
    public string? UpdatedBy { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualDesktopChannelRulesResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Ceiling, other.Ceiling)
        && global::Hyperfluid.Equality.Equal(Effective, other.Effective)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(Rule, other.Rule)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(UpdatedBy, other.UpdatedBy)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Ceiling));
        hash.Add(global::Hyperfluid.Equality.Hash(Effective));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(Rule));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
