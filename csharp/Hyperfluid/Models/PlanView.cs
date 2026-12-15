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
/// The current Plan of a Change, with what the machine says about it now.
/// </summary>
public sealed partial record PlanView
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>created_by</c> property.</summary>
    [JsonPropertyName("created_by")]
    public Guid? CreatedBy { get; init; }

    /// <summary>The <c>doc</c> property.</summary>
    [JsonPropertyName("doc")]
    public required PlanDoc Doc { get; init; }

    /// <summary>The <c>hash</c> property.</summary>
    [JsonPropertyName("hash")]
    public required string Hash { get; init; }

    /// <summary>
    /// I1 to I9 as they stand now: approvals, the Spec and the Tree move after a Plan is made.
    /// </summary>
    [JsonPropertyName("invariants")]
    public required IReadOnlyList<InvariantResult> Invariants { get; init; }

    /// <summary>The <c>notes</c> property.</summary>
    [JsonPropertyName("notes")]
    public required IReadOnlyList<ReviewNote> Notes { get; init; }

    /// <summary>The <c>plan_id</c> property.</summary>
    [JsonPropertyName("plan_id")]
    public required Guid PlanId { get; init; }

    /// <summary>The <c>revision</c> property.</summary>
    [JsonPropertyName("revision")]
    public required int Revision { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public required PlanScope Scope { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required PlanSource Source { get; init; }

    /// <summary>
    /// What the Change and the Tree say no longer equals the Plan's derived parts: edit or
    /// generate it again before it is approved.
    /// </summary>
    [JsonPropertyName("stale")]
    public required bool Stale { get; init; }

    /// <summary>The <c>tasks</c> property.</summary>
    [JsonPropertyName("tasks")]
    public required IReadOnlyList<PlanTask> Tasks { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PlanView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(CreatedBy, other.CreatedBy)
        && global::Hyperfluid.Equality.Equal(Doc, other.Doc)
        && global::Hyperfluid.Equality.Equal(Hash, other.Hash)
        && global::Hyperfluid.Equality.Equal(Invariants, other.Invariants)
        && global::Hyperfluid.Equality.Equal(Notes, other.Notes)
        && global::Hyperfluid.Equality.Equal(PlanId, other.PlanId)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(Stale, other.Stale)
        && global::Hyperfluid.Equality.Equal(Tasks, other.Tasks)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Doc));
        hash.Add(global::Hyperfluid.Equality.Hash(Hash));
        hash.Add(global::Hyperfluid.Equality.Hash(Invariants));
        hash.Add(global::Hyperfluid.Equality.Hash(Notes));
        hash.Add(global::Hyperfluid.Equality.Hash(PlanId));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(Stale));
        hash.Add(global::Hyperfluid.Equality.Hash(Tasks));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
