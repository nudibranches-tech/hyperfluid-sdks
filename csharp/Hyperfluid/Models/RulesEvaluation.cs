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
/// What a version needs before it is put in use, and the facts it was read from. <c>needed</c> empty:
/// no approval needed.
/// </summary>
public sealed partial record RulesEvaluation
{
    /// <summary>The <c>facts</c> property.</summary>
    [JsonPropertyName("facts")]
    public required VersionFacts Facts { get; init; }

    /// <summary>The <c>in_use</c> property.</summary>
    [JsonPropertyName("in_use")]
    public InUseVersion? InUse { get; init; }

    /// <summary>The <c>needed</c> property.</summary>
    [JsonPropertyName("needed")]
    public required IReadOnlyList<NeededApproval> Needed { get; init; }

    /// <summary>
    /// The organization's models could not be read: every model counts as outside, so the
    /// evaluation may ask more than it would.
    /// </summary>
    [JsonPropertyName("partial")]
    public required bool Partial { get; init; }

    /// <summary>
    /// The rules evaluated (the enabled ones), at their versions.
    /// </summary>
    [JsonPropertyName("rules")]
    public required IReadOnlyList<RuleRef> Rules { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RulesEvaluation? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Facts, other.Facts)
        && global::Hyperfluid.Equality.Equal(InUse, other.InUse)
        && global::Hyperfluid.Equality.Equal(Needed, other.Needed)
        && global::Hyperfluid.Equality.Equal(Partial, other.Partial)
        && global::Hyperfluid.Equality.Equal(Rules, other.Rules)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Facts));
        hash.Add(global::Hyperfluid.Equality.Hash(InUse));
        hash.Add(global::Hyperfluid.Equality.Hash(Needed));
        hash.Add(global::Hyperfluid.Equality.Hash(Partial));
        hash.Add(global::Hyperfluid.Equality.Hash(Rules));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
