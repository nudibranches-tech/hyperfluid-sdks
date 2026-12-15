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
/// The proposal of a Change, as the person reads it.
/// </summary>
public sealed partial record ProposalView
{
    /// <summary>The <c>at</c> property.</summary>
    [JsonPropertyName("at")]
    public required DateTimeOffset At { get; init; }

    /// <summary>The <c>edits</c> property.</summary>
    [JsonPropertyName("edits")]
    public required IReadOnlyList<ProposedEditView> Edits { get; init; }

    /// <summary>
    /// The run whose gaps it proposes: no person asked for it, the Builder found what the Spec
    /// lacked for that run's Tasks. Absent for an instruction's proposal.
    /// </summary>
    [JsonPropertyName("from_run")]
    public Guid? FromRun { get; init; }

    /// <summary>The <c>instruction</c> property.</summary>
    [JsonPropertyName("instruction")]
    public required string Instruction { get; init; }

    /// <summary>
    /// Why some edits no longer apply to the branch (it moved since they were drafted).
    /// </summary>
    [JsonPropertyName("issues")]
    public required IReadOnlyList<string> Issues { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required ProposalKind Kind { get; init; }

    /// <summary>The <c>needs_choice</c> property.</summary>
    [JsonPropertyName("needs_choice")]
    public NeedsChoice? NeedsChoice { get; init; }

    /// <summary>
    /// Drafted by the Builder on behalf of this person.
    /// </summary>
    [JsonPropertyName("on_behalf_of")]
    public required Guid OnBehalfOf { get; init; }

    /// <summary>
    /// The Builder's sentence about its edits ("I propose…").
    /// </summary>
    [JsonPropertyName("summary")]
    public required string Summary { get; init; }

    /// <summary>The <c>upgrade</c> property.</summary>
    [JsonPropertyName("upgrade")]
    public UpgradeEdit? Upgrade { get; init; }

    /// <summary>
    /// Its edits and upgrade, in a word: sent back as <c>version</c> to keep the whole proposal.
    /// </summary>
    [JsonPropertyName("version")]
    public required string Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ProposalView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(At, other.At)
        && global::Hyperfluid.Equality.Equal(Edits, other.Edits)
        && global::Hyperfluid.Equality.Equal(FromRun, other.FromRun)
        && global::Hyperfluid.Equality.Equal(Instruction, other.Instruction)
        && global::Hyperfluid.Equality.Equal(Issues, other.Issues)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(NeedsChoice, other.NeedsChoice)
        && global::Hyperfluid.Equality.Equal(OnBehalfOf, other.OnBehalfOf)
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(Upgrade, other.Upgrade)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(At));
        hash.Add(global::Hyperfluid.Equality.Hash(Edits));
        hash.Add(global::Hyperfluid.Equality.Hash(FromRun));
        hash.Add(global::Hyperfluid.Equality.Hash(Instruction));
        hash.Add(global::Hyperfluid.Equality.Hash(Issues));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(NeedsChoice));
        hash.Add(global::Hyperfluid.Equality.Hash(OnBehalfOf));
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(Upgrade));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
