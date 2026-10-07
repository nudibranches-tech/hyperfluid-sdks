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
/// GDrive source configuration
/// </summary>
public sealed partial record GDriveSourceConfig
{
    /// <summary>
    /// Optional folder prefix within the bucket
    /// </summary>
    [JsonPropertyName("prefix")]
    public string? Prefix { get; init; }

    /// <summary>
    /// The service account's PEM-encoded private key, as a literal.
    /// </summary>
    /// <remarks>
    /// Optional since #4002: a caller may send <c>private_key_secret</c> instead, and
    /// exactly one of the two is required. It stays a plain string so every
    /// client written before the secret form keeps working unchanged — and it
    /// remains the only form an already-created pipeline has.
    /// </remarks>
    [JsonPropertyName("private_key")]
    public string? PrivateKey { get; init; }

    /// <summary>The <c>private_key_secret</c> property.</summary>
    [JsonPropertyName("private_key_secret")]
    public SecretRef? PrivateKeySecret { get; init; }

    /// <summary>
    /// Service account email for GDrive connector authentication
    /// </summary>
    [JsonPropertyName("service_account_email")]
    public required string ServiceAccountEmail { get; init; }

    /// <summary>The <c>shared_drive_id</c> property.</summary>
    [JsonPropertyName("shared_drive_id")]
    public string? SharedDriveId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GDriveSourceConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(PrivateKey, other.PrivateKey)
        && global::Hyperfluid.Equality.Equal(PrivateKeySecret, other.PrivateKeySecret)
        && global::Hyperfluid.Equality.Equal(ServiceAccountEmail, other.ServiceAccountEmail)
        && global::Hyperfluid.Equality.Equal(SharedDriveId, other.SharedDriveId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(PrivateKey));
        hash.Add(global::Hyperfluid.Equality.Hash(PrivateKeySecret));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountEmail));
        hash.Add(global::Hyperfluid.Equality.Hash(SharedDriveId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
