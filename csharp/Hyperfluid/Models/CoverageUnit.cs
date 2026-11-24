// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CoverageUnit</c> object.</summary>
public sealed partial record CoverageUnit
{
    /// <summary>
    /// Required, <c>null</c> when unassigned.
    /// </summary>
    [JsonPropertyName("agent_id")]
    public string? AgentId { get; init; }

    /// <summary>The <c>attack_class</c> property.</summary>
    [JsonPropertyName("attack_class")]
    public required string AttackClass { get; init; }

    /// <summary>The <c>attempts</c> property.</summary>
    [JsonPropertyName("attempts")]
    public required IReadOnlyList<CoverageAttempt> Attempts { get; init; }

    /// <summary>The <c>boundary</c> property.</summary>
    [JsonPropertyName("boundary")]
    public required string Boundary { get; init; }

    /// <summary>The <c>canonical_refs</c> property.</summary>
    [JsonPropertyName("canonical_refs")]
    public required CanonicalRefs CanonicalRefs { get; init; }

    /// <summary>The <c>coverage_id</c> property.</summary>
    [JsonPropertyName("coverage_id")]
    public required string CoverageId { get; init; }

    /// <summary>The <c>excluded_blocks</c> property.</summary>
    [JsonPropertyName("excluded_blocks")]
    public required IReadOnlyList<ExcludedBlock> ExcludedBlocks { get; init; }

    /// <summary>
    /// The parent's bookkeeping of hunter hardening notes (<c>HUNTING.md</c>).
    /// </summary>
    [JsonPropertyName("hardening")]
    public IReadOnlyList<string>? Hardening { get; init; }

    /// <summary>The <c>lifecycle</c> property.</summary>
    [JsonPropertyName("lifecycle")]
    public string? Lifecycle { get; init; }

    /// <summary>The <c>local_checks</c> property.</summary>
    [JsonPropertyName("local_checks")]
    public required IReadOnlyList<LocalCheck> LocalChecks { get; init; }

    /// <summary>
    /// Required, <c>null</c> when no ordinary block applies.
    /// </summary>
    [JsonPropertyName("ordinary_attack_class_block")]
    public string? OrdinaryAttackClassBlock { get; init; }

    /// <summary>The <c>prior_status</c> property.</summary>
    [JsonPropertyName("prior_status")]
    public required PriorStatus PriorStatus { get; init; }

    /// <summary>The <c>result_fingerprints</c> property.</summary>
    [JsonPropertyName("result_fingerprints")]
    public required IReadOnlyList<string> ResultFingerprints { get; init; }

    /// <summary>The <c>reviewed_paths</c> property.</summary>
    [JsonPropertyName("reviewed_paths")]
    public required IReadOnlyList<string> ReviewedPaths { get; init; }

    /// <summary>The <c>selected_companion_blocks</c> property.</summary>
    [JsonPropertyName("selected_companion_blocks")]
    public required IReadOnlyList<string> SelectedCompanionBlocks { get; init; }

    /// <summary>The <c>starting_paths</c> property.</summary>
    [JsonPropertyName("starting_paths")]
    public required IReadOnlyList<string> StartingPaths { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required CoverageStatus Status { get; init; }

    /// <summary>The <c>subsystem</c> property.</summary>
    [JsonPropertyName("subsystem")]
    public required string Subsystem { get; init; }

    /// <summary>The <c>surface</c> property.</summary>
    [JsonPropertyName("surface")]
    public required string Surface { get; init; }

    /// <summary>The <c>unresolved</c> property.</summary>
    [JsonPropertyName("unresolved")]
    public required IReadOnlyList<string> Unresolved { get; init; }

    /// <summary>The <c>wave</c> property.</summary>
    [JsonPropertyName("wave")]
    public required int Wave { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CoverageUnit? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AgentId, other.AgentId)
        && global::Hyperfluid.Equality.Equal(AttackClass, other.AttackClass)
        && global::Hyperfluid.Equality.Equal(Attempts, other.Attempts)
        && global::Hyperfluid.Equality.Equal(Boundary, other.Boundary)
        && global::Hyperfluid.Equality.Equal(CanonicalRefs, other.CanonicalRefs)
        && global::Hyperfluid.Equality.Equal(CoverageId, other.CoverageId)
        && global::Hyperfluid.Equality.Equal(ExcludedBlocks, other.ExcludedBlocks)
        && global::Hyperfluid.Equality.Equal(Hardening, other.Hardening)
        && global::Hyperfluid.Equality.Equal(Lifecycle, other.Lifecycle)
        && global::Hyperfluid.Equality.Equal(LocalChecks, other.LocalChecks)
        && global::Hyperfluid.Equality.Equal(OrdinaryAttackClassBlock, other.OrdinaryAttackClassBlock)
        && global::Hyperfluid.Equality.Equal(PriorStatus, other.PriorStatus)
        && global::Hyperfluid.Equality.Equal(ResultFingerprints, other.ResultFingerprints)
        && global::Hyperfluid.Equality.Equal(ReviewedPaths, other.ReviewedPaths)
        && global::Hyperfluid.Equality.Equal(SelectedCompanionBlocks, other.SelectedCompanionBlocks)
        && global::Hyperfluid.Equality.Equal(StartingPaths, other.StartingPaths)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Subsystem, other.Subsystem)
        && global::Hyperfluid.Equality.Equal(Surface, other.Surface)
        && global::Hyperfluid.Equality.Equal(Unresolved, other.Unresolved)
        && global::Hyperfluid.Equality.Equal(Wave, other.Wave)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AgentId));
        hash.Add(global::Hyperfluid.Equality.Hash(AttackClass));
        hash.Add(global::Hyperfluid.Equality.Hash(Attempts));
        hash.Add(global::Hyperfluid.Equality.Hash(Boundary));
        hash.Add(global::Hyperfluid.Equality.Hash(CanonicalRefs));
        hash.Add(global::Hyperfluid.Equality.Hash(CoverageId));
        hash.Add(global::Hyperfluid.Equality.Hash(ExcludedBlocks));
        hash.Add(global::Hyperfluid.Equality.Hash(Hardening));
        hash.Add(global::Hyperfluid.Equality.Hash(Lifecycle));
        hash.Add(global::Hyperfluid.Equality.Hash(LocalChecks));
        hash.Add(global::Hyperfluid.Equality.Hash(OrdinaryAttackClassBlock));
        hash.Add(global::Hyperfluid.Equality.Hash(PriorStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(ResultFingerprints));
        hash.Add(global::Hyperfluid.Equality.Hash(ReviewedPaths));
        hash.Add(global::Hyperfluid.Equality.Hash(SelectedCompanionBlocks));
        hash.Add(global::Hyperfluid.Equality.Hash(StartingPaths));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Subsystem));
        hash.Add(global::Hyperfluid.Equality.Hash(Surface));
        hash.Add(global::Hyperfluid.Equality.Hash(Unresolved));
        hash.Add(global::Hyperfluid.Equality.Hash(Wave));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
