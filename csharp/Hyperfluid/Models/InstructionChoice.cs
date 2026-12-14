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
/// One way the Builder offers to go ("Use the institute's model"), with what it would need
/// approved.
/// </summary>
public sealed partial record InstructionChoice
{
    /// <summary>
    /// An estimate: the approvals the resources in <c>needs</c> would add to the version's under the
    /// catalog's rules, as they read now; empty: none expected. The gate of "Put in use" reads the
    /// version the instruction actually writes.
    /// </summary>
    [JsonPropertyName("approvals")]
    public required IReadOnlyList<NeededApproval> Approvals { get; init; }

    /// <summary>
    /// The instruction it sends to the Builder, word for word, as picking it sends it: show it
    /// before the person picks. Absent for a "not now" choice.
    /// </summary>
    [JsonPropertyName("instruction")]
    public string? Instruction { get; init; }

    /// <summary>
    /// A few words the person picks it by.
    /// </summary>
    [JsonPropertyName("label")]
    public required string Label { get; init; }

    /// <summary>
    /// Leave it for a later version: nothing changes now.
    /// </summary>
    [JsonPropertyName("later")]
    public required bool Later { get; init; }

    /// <summary>
    /// The resources it would add, as the Builder said; what its instruction ends up writing may
    /// differ.
    /// </summary>
    [JsonPropertyName("needs")]
    public required IReadOnlyList<ChoiceNeed> Needs { get; init; }

    /// <summary>
    /// The same estimate in the requester's words ("Needs the administrators: Apps that use an AI
    /// model are checked by the administrators."); empty: no approval expected.
    /// </summary>
    [JsonPropertyName("verdict")]
    public required IReadOnlyList<string> Verdict { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InstructionChoice? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Approvals, other.Approvals)
        && global::Hyperfluid.Equality.Equal(Instruction, other.Instruction)
        && global::Hyperfluid.Equality.Equal(Label, other.Label)
        && global::Hyperfluid.Equality.Equal(Later, other.Later)
        && global::Hyperfluid.Equality.Equal(Needs, other.Needs)
        && global::Hyperfluid.Equality.Equal(Verdict, other.Verdict)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Approvals));
        hash.Add(global::Hyperfluid.Equality.Hash(Instruction));
        hash.Add(global::Hyperfluid.Equality.Hash(Label));
        hash.Add(global::Hyperfluid.Equality.Hash(Later));
        hash.Add(global::Hyperfluid.Equality.Hash(Needs));
        hash.Add(global::Hyperfluid.Equality.Hash(Verdict));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
