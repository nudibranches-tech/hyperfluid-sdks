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
/// The release sign-off (ADR-0060 D13.5, "Validation" on the canvas): an approval of layer
/// <c>release</c> on its <c>content_hash</c>, given while it runs on Staging. It may accept known failures.
/// </summary>
public sealed partial record SignOffView
{
    /// <summary>
    /// The failing Examples the sign-off accepts ("1 failing: E-12, fix in C-215").
    /// </summary>
    [JsonPropertyName("accepted_failing")]
    public required IReadOnlyList<string> AcceptedFailing { get; init; }

    /// <summary>
    /// The Examples no Staging check ran, accepted explicitly by the person who signed off
    /// (decision D9 of the UX revision).
    /// </summary>
    [JsonPropertyName("accepted_unchecked")]
    public IReadOnlyList<string>? AcceptedUnchecked { get; init; }

    /// <summary>The <c>at</c> property.</summary>
    [JsonPropertyName("at")]
    public required DateTimeOffset At { get; init; }

    /// <summary>The <c>by</c> property.</summary>
    [JsonPropertyName("by")]
    public required Guid By { get; init; }

    /// <summary>The <c>checked</c> property.</summary>
    [JsonPropertyName("checked")]
    public int? Checked { get; init; }

    /// <summary>The <c>content_hash</c> property.</summary>
    [JsonPropertyName("content_hash")]
    public required string ContentHash { get; init; }

    /// <summary>
    /// The Examples of the release, and how many a Staging check ran, when the sign-off was given.
    /// </summary>
    [JsonPropertyName("examples")]
    public int? Examples { get; init; }

    /// <summary>
    /// Given under Solo: no second person was asked for.
    /// </summary>
    [JsonPropertyName("no_second_person")]
    public required bool NoSecondPerson { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SignOffView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AcceptedFailing, other.AcceptedFailing)
        && global::Hyperfluid.Equality.Equal(AcceptedUnchecked, other.AcceptedUnchecked)
        && global::Hyperfluid.Equality.Equal(At, other.At)
        && global::Hyperfluid.Equality.Equal(By, other.By)
        && global::Hyperfluid.Equality.Equal(Checked, other.Checked)
        && global::Hyperfluid.Equality.Equal(ContentHash, other.ContentHash)
        && global::Hyperfluid.Equality.Equal(Examples, other.Examples)
        && global::Hyperfluid.Equality.Equal(NoSecondPerson, other.NoSecondPerson)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AcceptedFailing));
        hash.Add(global::Hyperfluid.Equality.Hash(AcceptedUnchecked));
        hash.Add(global::Hyperfluid.Equality.Hash(At));
        hash.Add(global::Hyperfluid.Equality.Hash(By));
        hash.Add(global::Hyperfluid.Equality.Hash(Checked));
        hash.Add(global::Hyperfluid.Equality.Hash(ContentHash));
        hash.Add(global::Hyperfluid.Equality.Hash(Examples));
        hash.Add(global::Hyperfluid.Equality.Hash(NoSecondPerson));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
