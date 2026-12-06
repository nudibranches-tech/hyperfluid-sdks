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
/// A person as the register records them.
/// </summary>
public sealed partial record RegisterPerson
{
    /// <summary>
    /// The account no longer exists: <c>display</c> and <c>email</c> are the record.
    /// </summary>
    [JsonPropertyName("account_deleted")]
    public required bool AccountDeleted { get; init; }

    /// <summary>
    /// The name, as snapshotted when they acted if the account is gone.
    /// </summary>
    [JsonPropertyName("display")]
    public required string Display { get; init; }

    /// <summary>
    /// The address, as snapshotted. Only <c>request:audit</c> holders reach the
    /// register, so it is always shown here.
    /// </summary>
    [JsonPropertyName("email")]
    public required string Email { get; init; }

    /// <summary>
    /// <c>None</c> once the account was deleted.
    /// </summary>
    [JsonPropertyName("user_id")]
    public Guid? UserId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RegisterPerson? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccountDeleted, other.AccountDeleted)
        && global::Hyperfluid.Equality.Equal(Display, other.Display)
        && global::Hyperfluid.Equality.Equal(Email, other.Email)
        && global::Hyperfluid.Equality.Equal(UserId, other.UserId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccountDeleted));
        hash.Add(global::Hyperfluid.Equality.Hash(Display));
        hash.Add(global::Hyperfluid.Equality.Hash(Email));
        hash.Add(global::Hyperfluid.Equality.Hash(UserId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
