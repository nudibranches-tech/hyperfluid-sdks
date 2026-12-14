// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ReleaseView</c> object.</summary>
public sealed partial record ReleaseView
{
    /// <summary>The <c>build_id</c> property.</summary>
    [JsonPropertyName("build_id")]
    public Guid? BuildId { get; init; }

    /// <summary>The <c>changes</c> property.</summary>
    [JsonPropertyName("changes")]
    public required IReadOnlyList<CarriedChange> Changes { get; init; }

    /// <summary>
    /// The check the release carries for each of <c>examples</c>: written from the Example at release
    /// time, or why it could not be.
    /// </summary>
    [JsonPropertyName("check_plans")]
    public required IReadOnlyList<CheckPlan> CheckPlans { get; init; }

    /// <summary>The <c>checks</c> property.</summary>
    [JsonPropertyName("checks")]
    public required IReadOnlyList<GeneratedFile> Checks { get; init; }

    /// <summary>
    /// The person who made the release, and everyone who wrote a Change it carries.
    /// </summary>
    [JsonPropertyName("contributors")]
    public required IReadOnlyList<Guid> Contributors { get; init; }

    /// <summary>The <c>digests</c> property.</summary>
    [JsonPropertyName("digests")]
    public required IReadOnlyDictionary<string, string> Digests { get; init; }

    /// <summary>The <c>error</c> property.</summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>
    /// The Examples of the Spec version the release is made of, by id: what its checks and its
    /// sign-off answer for.
    /// </summary>
    [JsonPropertyName("examples")]
    public required IReadOnlyList<string> Examples { get; init; }

    /// <summary>
    /// The hash of the Production infrastructure plan.
    /// </summary>
    [JsonPropertyName("infra_hash")]
    public string? InfraHash { get; init; }

    /// <summary>The <c>next</c> property.</summary>
    [JsonPropertyName("next")]
    public required YggNextAction Next { get; init; }

    /// <summary>The <c>notes</c> property.</summary>
    [JsonPropertyName("notes")]
    public ReleaseNotes? Notes { get; init; }

    /// <summary>
    /// Every pin that put the release on an environment or took it off one, the oldest first.
    /// </summary>
    [JsonPropertyName("pins")]
    public required IReadOnlyList<PinLedgerRow> Pins { get; init; }

    /// <summary>The <c>release</c> property.</summary>
    [JsonPropertyName("release")]
    public required ReleaseSummary Release { get; init; }

    /// <summary>The <c>runtime</c> property.</summary>
    [JsonPropertyName("runtime")]
    public Runtime? Runtime { get; init; }

    /// <summary>
    /// One runtime per part.
    /// </summary>
    [JsonPropertyName("runtimes")]
    public IReadOnlyDictionary<string, Runtime>? Runtimes { get; init; }

    /// <summary>The <c>sign_off</c> property.</summary>
    [JsonPropertyName("sign_off")]
    public SignOffView? SignOff { get; init; }

    /// <summary>
    /// Stretches of <c>main</c> no Change carried: listed at the Production pin, refused under
    /// Organisation (<c>unreviewed_commits</c>), recorded under Solo.
    /// </summary>
    [JsonPropertyName("unreviewed_commits")]
    public required IReadOnlyList<CommitRange> UnreviewedCommits { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ReleaseView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BuildId, other.BuildId)
        && global::Hyperfluid.Equality.Equal(Changes, other.Changes)
        && global::Hyperfluid.Equality.Equal(CheckPlans, other.CheckPlans)
        && global::Hyperfluid.Equality.Equal(Checks, other.Checks)
        && global::Hyperfluid.Equality.Equal(Contributors, other.Contributors)
        && global::Hyperfluid.Equality.Equal(Digests, other.Digests)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Examples, other.Examples)
        && global::Hyperfluid.Equality.Equal(InfraHash, other.InfraHash)
        && global::Hyperfluid.Equality.Equal(Next, other.Next)
        && global::Hyperfluid.Equality.Equal(Notes, other.Notes)
        && global::Hyperfluid.Equality.Equal(Pins, other.Pins)
        && global::Hyperfluid.Equality.Equal(Release, other.Release)
        && global::Hyperfluid.Equality.Equal(Runtime, other.Runtime)
        && global::Hyperfluid.Equality.Equal(Runtimes, other.Runtimes)
        && global::Hyperfluid.Equality.Equal(SignOff, other.SignOff)
        && global::Hyperfluid.Equality.Equal(UnreviewedCommits, other.UnreviewedCommits)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BuildId));
        hash.Add(global::Hyperfluid.Equality.Hash(Changes));
        hash.Add(global::Hyperfluid.Equality.Hash(CheckPlans));
        hash.Add(global::Hyperfluid.Equality.Hash(Checks));
        hash.Add(global::Hyperfluid.Equality.Hash(Contributors));
        hash.Add(global::Hyperfluid.Equality.Hash(Digests));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Examples));
        hash.Add(global::Hyperfluid.Equality.Hash(InfraHash));
        hash.Add(global::Hyperfluid.Equality.Hash(Next));
        hash.Add(global::Hyperfluid.Equality.Hash(Notes));
        hash.Add(global::Hyperfluid.Equality.Hash(Pins));
        hash.Add(global::Hyperfluid.Equality.Hash(Release));
        hash.Add(global::Hyperfluid.Equality.Hash(Runtime));
        hash.Add(global::Hyperfluid.Equality.Hash(Runtimes));
        hash.Add(global::Hyperfluid.Equality.Hash(SignOff));
        hash.Add(global::Hyperfluid.Equality.Hash(UnreviewedCommits));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
