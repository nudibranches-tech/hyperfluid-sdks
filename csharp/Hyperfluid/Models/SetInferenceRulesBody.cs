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
/// The rules to change; an absent field is left as it is. Written in dependency order, each
/// change recorded in the organization's audit log.
/// </summary>
public sealed partial record SetInferenceRulesBody
{
    /// <summary>The <c>client_tags</c> property.</summary>
    [JsonPropertyName("client_tags")]
    public bool? ClientTags { get; init; }

    /// <summary>
    /// Can be turned on only while overflow to the federation is on after the save.
    /// </summary>
    [JsonPropertyName("overflow_external")]
    public bool? OverflowExternal { get; init; }

    /// <summary>The <c>overflow_federation</c> property.</summary>
    [JsonPropertyName("overflow_federation")]
    public bool? OverflowFederation { get; init; }

    /// <summary>
    /// The whole list. New names come from the platform vocabulary; the platform's own
    /// certifications stay.
    /// </summary>
    [JsonPropertyName("required_certifications")]
    public IReadOnlyList<string>? RequiredCertifications { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SetInferenceRulesBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClientTags, other.ClientTags)
        && global::Hyperfluid.Equality.Equal(OverflowExternal, other.OverflowExternal)
        && global::Hyperfluid.Equality.Equal(OverflowFederation, other.OverflowFederation)
        && global::Hyperfluid.Equality.Equal(RequiredCertifications, other.RequiredCertifications)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClientTags));
        hash.Add(global::Hyperfluid.Equality.Hash(OverflowExternal));
        hash.Add(global::Hyperfluid.Equality.Hash(OverflowFederation));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredCertifications));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
