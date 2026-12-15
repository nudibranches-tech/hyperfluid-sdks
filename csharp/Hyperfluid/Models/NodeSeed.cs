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
/// What a new product starts from (ADR-0060 D13.2, the v4 journey's New product).
/// </summary>
public sealed partial record NodeSeed
{
    /// <summary>
    /// The later versions the person chose not to build yet ("Choose a first version"): kept with
    /// the product, out of its Spec, until they ask for them. <c>spec.versions</c> holds the version
    /// built now, whose needs become the product's resources.
    /// </summary>
    [JsonPropertyName("next_versions")]
    public IReadOnlyList<NextVersion>? NextVersions { get; init; }

    /// <summary>The <c>release_mode</c> property.</summary>
    [JsonPropertyName("release_mode")]
    public ReleaseMode? ReleaseMode { get; init; }

    /// <summary>The <c>spec</c> property.</summary>
    [JsonPropertyName("spec")]
    public required DraftSpec Spec { get; init; }

    /// <summary>
    /// The reference design: <c>internal-web-app-python-v3</c>, the only one offered, and the default
    /// when absent; any other is refused.
    /// </summary>
    [JsonPropertyName("template")]
    public string? Template { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NodeSeed? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(NextVersions, other.NextVersions)
        && global::Hyperfluid.Equality.Equal(ReleaseMode, other.ReleaseMode)
        && global::Hyperfluid.Equality.Equal(Spec, other.Spec)
        && global::Hyperfluid.Equality.Equal(Template, other.Template)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(NextVersions));
        hash.Add(global::Hyperfluid.Equality.Hash(ReleaseMode));
        hash.Add(global::Hyperfluid.Equality.Hash(Spec));
        hash.Add(global::Hyperfluid.Equality.Hash(Template));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
