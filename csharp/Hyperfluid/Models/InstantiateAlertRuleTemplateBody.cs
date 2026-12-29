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
/// What a caller chooses when it instantiates a template.
/// </summary>
public sealed partial record InstantiateAlertRuleTemplateBody
{
    /// <summary>
    /// Channels of the organization to deliver to. Empty or omitted: the
    /// organization's default routing.
    /// </summary>
    [JsonPropertyName("channel_ids")]
    public IReadOnlyList<Guid>? ChannelIds { get; init; }

    /// <summary>The <c>critical_value</c> property.</summary>
    [JsonPropertyName("critical_value")]
    public double? CriticalValue { get; init; }

    /// <summary>
    /// The template's own duration when omitted.
    /// </summary>
    [JsonPropertyName("for_seconds")]
    public int? ForSeconds { get; init; }

    /// <summary>
    /// Display name of the resource on the alert. The id when omitted.
    /// </summary>
    [JsonPropertyName("resource_name")]
    public string? ResourceName { get; init; }

    /// <summary>
    /// The id of the watched resource: the Kafka service, stream connector,
    /// Flink deployment or database the template's kind names.
    /// </summary>
    [JsonPropertyName("resource_ref")]
    public required string ResourceRef { get; init; }

    /// <summary>
    /// Omit both tiers for the template's defaults. Setting one sets exactly the
    /// tiers given.
    /// </summary>
    [JsonPropertyName("warning_value")]
    public double? WarningValue { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InstantiateAlertRuleTemplateBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChannelIds, other.ChannelIds)
        && global::Hyperfluid.Equality.Equal(CriticalValue, other.CriticalValue)
        && global::Hyperfluid.Equality.Equal(ForSeconds, other.ForSeconds)
        && global::Hyperfluid.Equality.Equal(ResourceName, other.ResourceName)
        && global::Hyperfluid.Equality.Equal(ResourceRef, other.ResourceRef)
        && global::Hyperfluid.Equality.Equal(WarningValue, other.WarningValue)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChannelIds));
        hash.Add(global::Hyperfluid.Equality.Hash(CriticalValue));
        hash.Add(global::Hyperfluid.Equality.Hash(ForSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceName));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceRef));
        hash.Add(global::Hyperfluid.Equality.Hash(WarningValue));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
