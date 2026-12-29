// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>IssueTemporaryPasswordRequest</c> object.</summary>
public sealed partial record IssueTemporaryPasswordRequest
{
    /// <summary>
    /// A random name the client gives this password, no secret: it tells it from
    /// another one of the same member, and gives up that one alone.
    /// </summary>
    [JsonPropertyName("password_id")]
    public required Guid PasswordId { get; init; }

    /// <summary>
    /// What PostgreSQL stores for the password, never the password:
    /// <c>SCRAM-SHA-256$&lt;iterations&gt;:&lt;salt&gt;$&lt;StoredKey&gt;:&lt;ServerKey&gt;</c>, with a salt
    /// of 16 bytes and 4096 to 100000 iterations.
    /// </summary>
    [JsonPropertyName("scram_verifier")]
    public required string ScramVerifier { get; init; }

    /// <summary>
    /// How long it lasts. An hour when absent, or the organization's maximum
    /// when that is less.
    /// </summary>
    [JsonPropertyName("ttl_seconds")]
    public long? TtlSeconds { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IssueTemporaryPasswordRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(PasswordId, other.PasswordId)
        && global::Hyperfluid.Equality.Equal(ScramVerifier, other.ScramVerifier)
        && global::Hyperfluid.Equality.Equal(TtlSeconds, other.TtlSeconds)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(PasswordId));
        hash.Add(global::Hyperfluid.Equality.Hash(ScramVerifier));
        hash.Add(global::Hyperfluid.Equality.Hash(TtlSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
