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
/// The end: the assembled Spec (a draft) or the stored Plan (a Plan), the lines dropped and
/// what is still wrong.
/// </summary>
public sealed partial record DraftEventDoneVariant
{
    /// <summary>The <c>dropped</c> property.</summary>
    [JsonPropertyName("dropped")]
    public required int Dropped { get; init; }

    /// <summary>The <c>issues</c> property.</summary>
    [JsonPropertyName("issues")]
    public required IReadOnlyList<string> Issues { get; init; }

    /// <summary>The <c>plan</c> property.</summary>
    [JsonPropertyName("plan")]
    public PlanView? Plan { get; init; }

    /// <summary>The <c>spec</c> property.</summary>
    [JsonPropertyName("spec")]
    public DraftSpec? Spec { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "done";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DraftEventDoneVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Dropped, other.Dropped)
        && global::Hyperfluid.Equality.Equal(Issues, other.Issues)
        && global::Hyperfluid.Equality.Equal(Plan, other.Plan)
        && global::Hyperfluid.Equality.Equal(Spec, other.Spec)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Dropped));
        hash.Add(global::Hyperfluid.Equality.Hash(Issues));
        hash.Add(global::Hyperfluid.Equality.Hash(Plan));
        hash.Add(global::Hyperfluid.Equality.Hash(Spec));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
