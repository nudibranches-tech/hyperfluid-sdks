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
/// What reading a level's own list left out.
/// </summary>
public sealed partial record EgressLevelReportDto
{
    /// <summary>
    /// Entries that do not validate, or whose expiry cannot be read.
    /// </summary>
    [JsonPropertyName("invalid")]
    public required IReadOnlyList<string> Invalid { get; init; }

    /// <summary>
    /// References to a platform rule that does not exist or does not apply.
    /// </summary>
    [JsonPropertyName("missing_platform_rules")]
    public required IReadOnlyList<string> MissingPlatformRules { get; init; }

    /// <summary>
    /// Entries the level above does not cover (they open nothing).
    /// </summary>
    [JsonPropertyName("not_covered")]
    public required IReadOnlyList<string> NotCovered { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EgressLevelReportDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Invalid, other.Invalid)
        && global::Hyperfluid.Equality.Equal(MissingPlatformRules, other.MissingPlatformRules)
        && global::Hyperfluid.Equality.Equal(NotCovered, other.NotCovered)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Invalid));
        hash.Add(global::Hyperfluid.Equality.Hash(MissingPlatformRules));
        hash.Add(global::Hyperfluid.Equality.Hash(NotCovered));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
