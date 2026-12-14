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
/// What the browser sends to draft a Spec.
/// </summary>
public sealed partial record DraftRequest
{
    /// <summary>
    /// What the person answered to the questions of the first draft, and anything they added.
    /// </summary>
    [JsonPropertyName("answers")]
    public IReadOnlyList<DraftAnswer>? Answers { get; init; }

    /// <summary>The <c>current</c> property.</summary>
    [JsonPropertyName("current")]
    public DraftSpec? Current { get; init; }

    /// <summary>The <c>file</c> property.</summary>
    [JsonPropertyName("file")]
    public FileSummary? File { get; init; }

    /// <summary>The <c>focus</c> property.</summary>
    [JsonPropertyName("focus")]
    public DraftFocus? Focus { get; init; }

    /// <summary>
    /// The product's name, when they gave one.
    /// </summary>
    [JsonPropertyName("name")]
    public string? Name { get; init; }

    /// <summary>
    /// The group the product goes in.
    /// </summary>
    [JsonPropertyName("parent_id")]
    public Guid? ParentId { get; init; }

    /// <summary>
    /// What the person wants, in their words (at most 4000 characters).
    /// </summary>
    [JsonPropertyName("sentence")]
    public required string Sentence { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DraftRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Answers, other.Answers)
        && global::Hyperfluid.Equality.Equal(Current, other.Current)
        && global::Hyperfluid.Equality.Equal(File, other.File)
        && global::Hyperfluid.Equality.Equal(Focus, other.Focus)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(ParentId, other.ParentId)
        && global::Hyperfluid.Equality.Equal(Sentence, other.Sentence)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Answers));
        hash.Add(global::Hyperfluid.Equality.Hash(Current));
        hash.Add(global::Hyperfluid.Equality.Hash(File));
        hash.Add(global::Hyperfluid.Equality.Hash(Focus));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(ParentId));
        hash.Add(global::Hyperfluid.Equality.Hash(Sentence));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
