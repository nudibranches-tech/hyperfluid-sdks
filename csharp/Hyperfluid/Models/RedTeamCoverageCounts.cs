// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RedTeamCoverageCounts</c> object.</summary>
public sealed partial record RedTeamCoverageCounts
{
    /// <summary>The <c>blocked</c> property.</summary>
    [JsonPropertyName("blocked")]
    public required int Blocked { get; init; }

    /// <summary>The <c>candidate</c> property.</summary>
    [JsonPropertyName("candidate")]
    public required int Candidate { get; init; }

    /// <summary>The <c>covered</c> property.</summary>
    [JsonPropertyName("covered")]
    public required int Covered { get; init; }

    /// <summary>The <c>deferred</c> property.</summary>
    [JsonPropertyName("deferred")]
    public required int Deferred { get; init; }

    /// <summary>The <c>in_progress</c> property.</summary>
    [JsonPropertyName("in_progress")]
    public required int InProgress { get; init; }

    /// <summary>The <c>not_applicable</c> property.</summary>
    [JsonPropertyName("not_applicable")]
    public required int NotApplicable { get; init; }

    /// <summary>The <c>out_of_scope</c> property.</summary>
    [JsonPropertyName("out_of_scope")]
    public required int OutOfScope { get; init; }

    /// <summary>The <c>planned</c> property.</summary>
    [JsonPropertyName("planned")]
    public required int Planned { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamCoverageCounts? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Blocked, other.Blocked)
        && global::Hyperfluid.Equality.Equal(Candidate, other.Candidate)
        && global::Hyperfluid.Equality.Equal(Covered, other.Covered)
        && global::Hyperfluid.Equality.Equal(Deferred, other.Deferred)
        && global::Hyperfluid.Equality.Equal(InProgress, other.InProgress)
        && global::Hyperfluid.Equality.Equal(NotApplicable, other.NotApplicable)
        && global::Hyperfluid.Equality.Equal(OutOfScope, other.OutOfScope)
        && global::Hyperfluid.Equality.Equal(Planned, other.Planned)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Blocked));
        hash.Add(global::Hyperfluid.Equality.Hash(Candidate));
        hash.Add(global::Hyperfluid.Equality.Hash(Covered));
        hash.Add(global::Hyperfluid.Equality.Hash(Deferred));
        hash.Add(global::Hyperfluid.Equality.Hash(InProgress));
        hash.Add(global::Hyperfluid.Equality.Hash(NotApplicable));
        hash.Add(global::Hyperfluid.Equality.Hash(OutOfScope));
        hash.Add(global::Hyperfluid.Equality.Hash(Planned));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
