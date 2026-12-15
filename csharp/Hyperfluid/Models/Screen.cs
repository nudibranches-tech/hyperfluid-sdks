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
/// A page of the product with its states (<c>s&lt;n&gt;</c>, shown S-n). The fields after <c>actions</c> came with
/// ADR-0060 D14: each is skipped when empty, so a v1 Screen keeps its hash and its approvals.
/// </summary>
public sealed partial record Screen
{
    /// <summary>
    /// <c>create</c>, <c>update</c> or a transition of the entity.
    /// </summary>
    [JsonPropertyName("actions")]
    public IReadOnlyList<string>? Actions { get; init; }

    /// <summary>
    /// The entity it shows, when it shows one.
    /// </summary>
    [JsonPropertyName("entity")]
    public string? Entity { get; init; }

    /// <summary>
    /// Field ids of the entity.
    /// </summary>
    [JsonPropertyName("fields")]
    public IReadOnlyList<string>? Fields { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// What is where, the emphasis, the density: at most 500 characters.
    /// </summary>
    [JsonPropertyName("look")]
    public string? Look { get; init; }

    /// <summary>
    /// Where it is in the app (<c>/batches/{id}</c>).
    /// </summary>
    [JsonPropertyName("path")]
    public string? Path { get; init; }

    /// <summary>The <c>purpose</c> property.</summary>
    [JsonPropertyName("purpose")]
    public string? Purpose { get; init; }

    /// <summary>
    /// The Role ids it is for.
    /// </summary>
    [JsonPropertyName("roles")]
    public IReadOnlyList<string>? Roles { get; init; }

    /// <summary>
    /// The Need, Example, Access and Rule ids it serves.
    /// </summary>
    [JsonPropertyName("serves")]
    public IReadOnlyList<string>? Serves { get; init; }

    /// <summary>The <c>states</c> property.</summary>
    [JsonPropertyName("states")]
    public IReadOnlyList<ScreenState>? States { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>
    /// The widths it is rendered at; none written reads from its Roles' devices.
    /// </summary>
    [JsonPropertyName("widths")]
    public IReadOnlyList<int>? Widths { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Screen? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Actions, other.Actions)
        && global::Hyperfluid.Equality.Equal(Entity, other.Entity)
        && global::Hyperfluid.Equality.Equal(Fields, other.Fields)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Look, other.Look)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Purpose, other.Purpose)
        && global::Hyperfluid.Equality.Equal(Roles, other.Roles)
        && global::Hyperfluid.Equality.Equal(Serves, other.Serves)
        && global::Hyperfluid.Equality.Equal(States, other.States)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(Widths, other.Widths)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Actions));
        hash.Add(global::Hyperfluid.Equality.Hash(Entity));
        hash.Add(global::Hyperfluid.Equality.Hash(Fields));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Look));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Purpose));
        hash.Add(global::Hyperfluid.Equality.Hash(Roles));
        hash.Add(global::Hyperfluid.Equality.Hash(Serves));
        hash.Add(global::Hyperfluid.Equality.Hash(States));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(Widths));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
