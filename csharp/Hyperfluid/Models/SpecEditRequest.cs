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
/// Edits of the Spec, into a draft.
/// </summary>
public sealed partial record SpecEditRequest
{
    /// <summary>
    /// The Change to write into ("Add to C-n"). Absent: the caller's current draft, created by the
    /// first edit.
    /// </summary>
    [JsonPropertyName("change_id")]
    public Guid? ChangeId { get; init; }

    /// <summary>The <c>edits</c> property.</summary>
    [JsonPropertyName("edits")]
    public required IReadOnlyList<ItemEdit> Edits { get; init; }

    /// <summary>
    /// Start a new draft for these edits ("New change").
    /// </summary>
    [JsonPropertyName("new_change")]
    public bool? NewChange { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SpecEditRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChangeId, other.ChangeId)
        && global::Hyperfluid.Equality.Equal(Edits, other.Edits)
        && global::Hyperfluid.Equality.Equal(NewChange, other.NewChange)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeId));
        hash.Add(global::Hyperfluid.Equality.Hash(Edits));
        hash.Add(global::Hyperfluid.Equality.Hash(NewChange));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
