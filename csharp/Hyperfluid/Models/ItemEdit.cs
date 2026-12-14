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
/// One edit of one item. <c>body</c> is the item as the caller wants it, by kind:
/// Need <c>{text, shall}</c>, Rule <c>{text}</c>, Example <c>{need, rules, given, when, then, title?}</c>,
/// Access <c>{role, entity, actions}</c>, Entity <c>{label, fields, id?}</c> (each field <c>{label, kind,
/// required?, values?, refers_to?, id?}</c>), Decision <c>{title, text?, status}</c>, Resource <c>{id, part,
/// kind, name, config?, existing?, previews?}</c> (as <c>resources.yaml</c> writes it; a modify keeps its
/// id and its kind).
/// </summary>
public sealed partial record ItemEdit
{
    /// <summary>The <c>body</c> property.</summary>
    [JsonPropertyName("body")]
    public JsonNode? Body { get; init; }

    /// <summary>
    /// The capability (<c>specs/&lt;capability&gt;/</c>) the item is written in.
    /// </summary>
    [JsonPropertyName("capability")]
    public required string Capability { get; init; }

    /// <summary>
    /// The item's hash as the caller read it: an item that changed since is 409 <c>item_moved</c>.
    /// </summary>
    [JsonPropertyName("expected_hash")]
    public string? ExpectedHash { get; init; }

    /// <summary>
    /// The item to modify or remove; absent for an add, which gets the next display id.
    /// </summary>
    [JsonPropertyName("item_id")]
    public string? ItemId { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required EditKind Kind { get; init; }

    /// <summary>The <c>op</c> property.</summary>
    [JsonPropertyName("op")]
    public required EditOp Op { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ItemEdit? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Body, other.Body)
        && global::Hyperfluid.Equality.Equal(Capability, other.Capability)
        && global::Hyperfluid.Equality.Equal(ExpectedHash, other.ExpectedHash)
        && global::Hyperfluid.Equality.Equal(ItemId, other.ItemId)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Op, other.Op)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Body));
        hash.Add(global::Hyperfluid.Equality.Hash(Capability));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpectedHash));
        hash.Add(global::Hyperfluid.Equality.Hash(ItemId));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Op));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
