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
/// A saved New product: its id (the one its pages' URLs carry), its name, the workshop's state,
/// and, once an app was created from it, that app.
/// </summary>
public sealed partial record SavedProductDraft
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>form</c> property.</summary>
    [JsonPropertyName("form")]
    public required IReadOnlyDictionary<string, JsonNode> Form { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// The app created from it. A draft used for an app is kept (which conversation an app came
    /// from), and its pages send on to the app's.
    /// </summary>
    [JsonPropertyName("product_id")]
    public Guid? ProductId { get; init; }

    /// <summary>The <c>saved_at</c> property.</summary>
    [JsonPropertyName("saved_at")]
    public required DateTimeOffset SavedAt { get; init; }

    /// <summary>
    /// When the app was created from it; absent while it is a draft in progress.
    /// </summary>
    [JsonPropertyName("used_at")]
    public DateTimeOffset? UsedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SavedProductDraft? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Form, other.Form)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(ProductId, other.ProductId)
        && global::Hyperfluid.Equality.Equal(SavedAt, other.SavedAt)
        && global::Hyperfluid.Equality.Equal(UsedAt, other.UsedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Form));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(ProductId));
        hash.Add(global::Hyperfluid.Equality.Hash(SavedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(UsedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
