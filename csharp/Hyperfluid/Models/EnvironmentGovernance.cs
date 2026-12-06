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
/// What an organization says about an environment.
/// </summary>
public sealed partial record EnvironmentGovernance
{
    /// <summary>The <c>classification</c> property.</summary>
    [JsonPropertyName("classification")]
    public EnvironmentLabel? Classification { get; init; }

    /// <summary>
    /// Whether members of the organization may find the environment by name in
    /// the directory, to ask for access to it.
    /// </summary>
    [JsonPropertyName("discoverable")]
    public required bool Discoverable { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EnvironmentGovernance? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Classification, other.Classification)
        && global::Hyperfluid.Equality.Equal(Discoverable, other.Discoverable)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Classification));
        hash.Add(global::Hyperfluid.Equality.Hash(Discoverable));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
