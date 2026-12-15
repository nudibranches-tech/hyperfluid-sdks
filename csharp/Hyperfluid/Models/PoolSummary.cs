// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PoolSummary</c> object.</summary>
public sealed partial record PoolSummary
{
    /// <summary>The <c>failed_sign_ins_24h</c> property.</summary>
    [JsonPropertyName("failed_sign_ins_24h")]
    public required long FailedSignIns24h { get; init; }

    /// <summary>The <c>monthly_active_users</c> property.</summary>
    [JsonPropertyName("monthly_active_users")]
    public required long MonthlyActiveUsers { get; init; }

    /// <summary>The <c>passkey_sign_ins_24h</c> property.</summary>
    [JsonPropertyName("passkey_sign_ins_24h")]
    public required long PasskeySignIns24h { get; init; }

    /// <summary>The <c>sign_ins_24h</c> property.</summary>
    [JsonPropertyName("sign_ins_24h")]
    public required long SignIns24h { get; init; }

    /// <summary>The <c>users</c> property.</summary>
    [JsonPropertyName("users")]
    public required long Users { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PoolSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(FailedSignIns24h, other.FailedSignIns24h)
        && global::Hyperfluid.Equality.Equal(MonthlyActiveUsers, other.MonthlyActiveUsers)
        && global::Hyperfluid.Equality.Equal(PasskeySignIns24h, other.PasskeySignIns24h)
        && global::Hyperfluid.Equality.Equal(SignIns24h, other.SignIns24h)
        && global::Hyperfluid.Equality.Equal(Users, other.Users)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(FailedSignIns24h));
        hash.Add(global::Hyperfluid.Equality.Hash(MonthlyActiveUsers));
        hash.Add(global::Hyperfluid.Equality.Hash(PasskeySignIns24h));
        hash.Add(global::Hyperfluid.Equality.Hash(SignIns24h));
        hash.Add(global::Hyperfluid.Equality.Hash(Users));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
