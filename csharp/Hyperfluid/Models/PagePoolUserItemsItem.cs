// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PagePoolUserItemsItem</c> object.</summary>
public sealed partial record PagePoolUserItemsItem
{
    /// <summary>
    /// Names of the connections the user signs in with, besides a password.
    /// </summary>
    [JsonPropertyName("connections")]
    public required IReadOnlyList<string> Connections { get; init; }

    /// <summary>
    /// Milliseconds since the epoch.
    /// </summary>
    [JsonPropertyName("created_at")]
    public long? CreatedAt { get; init; }

    /// <summary>The <c>email</c> property.</summary>
    [JsonPropertyName("email")]
    public string? Email { get; init; }

    /// <summary>The <c>email_verified</c> property.</summary>
    [JsonPropertyName("email_verified")]
    public required bool EmailVerified { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The <c>first_name</c> property.</summary>
    [JsonPropertyName("first_name")]
    public string? FirstName { get; init; }

    /// <summary>
    /// Whether the user has a password credential. Only set when a single
    /// user is read; absent from list results, which would need one extra
    /// call per user.
    /// </summary>
    [JsonPropertyName("has_password")]
    public bool? HasPassword { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>last_name</c> property.</summary>
    [JsonPropertyName("last_name")]
    public string? LastName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PagePoolUserItemsItem? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Connections, other.Connections)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Email, other.Email)
        && global::Hyperfluid.Equality.Equal(EmailVerified, other.EmailVerified)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(FirstName, other.FirstName)
        && global::Hyperfluid.Equality.Equal(HasPassword, other.HasPassword)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LastName, other.LastName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Connections));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Email));
        hash.Add(global::Hyperfluid.Equality.Hash(EmailVerified));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstName));
        hash.Add(global::Hyperfluid.Equality.Hash(HasPassword));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LastName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
