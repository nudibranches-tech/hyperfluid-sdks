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
/// "Examples passing p / n": how many Examples the latest evidence at the Spec version (the
/// version's Build tests and the Staging checks) passes, fails, or never ran; beside it, the
/// Rules no Example exercises and no hook enforces, and the Access entries nothing enforces.
/// </summary>
public sealed partial record Coverage
{
    /// <summary>The <c>access_not_enforced</c> property.</summary>
    [JsonPropertyName("access_not_enforced")]
    public required int AccessNotEnforced { get; init; }

    /// <summary>The <c>examples</c> property.</summary>
    [JsonPropertyName("examples")]
    public required int Examples { get; init; }

    /// <summary>The <c>failing</c> property.</summary>
    [JsonPropertyName("failing")]
    public required int Failing { get; init; }

    /// <summary>The <c>not_tested</c> property.</summary>
    [JsonPropertyName("not_tested")]
    public required int NotTested { get; init; }

    /// <summary>The <c>passing</c> property.</summary>
    [JsonPropertyName("passing")]
    public required int Passing { get; init; }

    /// <summary>The <c>rules_not_covered</c> property.</summary>
    [JsonPropertyName("rules_not_covered")]
    public required int RulesNotCovered { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Coverage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccessNotEnforced, other.AccessNotEnforced)
        && global::Hyperfluid.Equality.Equal(Examples, other.Examples)
        && global::Hyperfluid.Equality.Equal(Failing, other.Failing)
        && global::Hyperfluid.Equality.Equal(NotTested, other.NotTested)
        && global::Hyperfluid.Equality.Equal(Passing, other.Passing)
        && global::Hyperfluid.Equality.Equal(RulesNotCovered, other.RulesNotCovered)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccessNotEnforced));
        hash.Add(global::Hyperfluid.Equality.Hash(Examples));
        hash.Add(global::Hyperfluid.Equality.Hash(Failing));
        hash.Add(global::Hyperfluid.Equality.Hash(NotTested));
        hash.Add(global::Hyperfluid.Equality.Hash(Passing));
        hash.Add(global::Hyperfluid.Equality.Hash(RulesNotCovered));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
