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
/// The organization's inference routing rules, with what a new value must respect.
/// </summary>
public sealed partial record InferenceRulesView
{
    /// <summary>
    /// Whether federation is enabled on this installation. Off, the rules govern nothing and
    /// cannot be set.
    /// </summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>
    /// The certifications an organization may require: those the platform asserts on a site or
    /// names in a routing policy.
    /// </summary>
    [JsonPropertyName("known_certifications")]
    public required IReadOnlyList<string> KnownCertifications { get; init; }

    /// <summary>
    /// Certifications the platform requires of every organization (the rule's platform default):
    /// the organization's list keeps them.
    /// </summary>
    [JsonPropertyName("platform_certifications")]
    public required IReadOnlyList<string> PlatformCertifications { get; init; }

    /// <summary>
    /// The four rules, in dependency order.
    /// </summary>
    [JsonPropertyName("rules")]
    public required IReadOnlyList<InferenceRuleView> Rules { get; init; }

    /// <summary>
    /// The platform tag vocabulary: which certifications each tag demands.
    /// </summary>
    [JsonPropertyName("tag_requirements")]
    public required IReadOnlyList<TagCertificationRequirement> TagRequirements { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InferenceRulesView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(KnownCertifications, other.KnownCertifications)
        && global::Hyperfluid.Equality.Equal(PlatformCertifications, other.PlatformCertifications)
        && global::Hyperfluid.Equality.Equal(Rules, other.Rules)
        && global::Hyperfluid.Equality.Equal(TagRequirements, other.TagRequirements)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(KnownCertifications));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformCertifications));
        hash.Add(global::Hyperfluid.Equality.Hash(Rules));
        hash.Add(global::Hyperfluid.Equality.Hash(TagRequirements));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
