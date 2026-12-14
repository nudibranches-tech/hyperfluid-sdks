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
/// What one version of an app touches, as the rules read it.
/// </summary>
public sealed partial record VersionFacts
{
    /// <summary>
    /// The parts exposed on their public route, as the deploy wires them (<c>wiring.expose</c>): the
    /// <c>web</c> parts of the version's <c>yggdrasil.yaml</c>. Reachable from outside the organization.
    /// </summary>
    [JsonPropertyName("exposed")]
    public IReadOnlyList<string>? Exposed { get; init; }

    /// <summary>The <c>models</c> property.</summary>
    [JsonPropertyName("models")]
    public required IReadOnlyList<ModelFact> Models { get; init; }

    /// <summary>
    /// The monthly ceiling of the app's model keys in Production, in credits (rounded up): the
    /// only cost the platform knows of an app before it runs.
    /// </summary>
    [JsonPropertyName("monthly_credits")]
    public required long MonthlyCredits { get; init; }

    /// <summary>The <c>resources</c> property.</summary>
    [JsonPropertyName("resources")]
    public required IReadOnlyList<ResourceFact> Resources { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VersionFacts? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Exposed, other.Exposed)
        && global::Hyperfluid.Equality.Equal(Models, other.Models)
        && global::Hyperfluid.Equality.Equal(MonthlyCredits, other.MonthlyCredits)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Exposed));
        hash.Add(global::Hyperfluid.Equality.Hash(Models));
        hash.Add(global::Hyperfluid.Equality.Hash(MonthlyCredits));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
