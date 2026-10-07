// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>TestImapConnectionRequest</c> object.</summary>
public sealed partial record TestImapConnectionRequest
{
    /// <summary>The <c>ca_cert</c> property.</summary>
    [JsonPropertyName("ca_cert")]
    public string? CaCert { get; init; }

    /// <summary>The <c>folder</c> property.</summary>
    [JsonPropertyName("folder")]
    public required string Folder { get; init; }

    /// <summary>The <c>host</c> property.</summary>
    [JsonPropertyName("host")]
    public required string Host { get; init; }

    /// <summary>
    /// The mailbox password, as a literal.
    /// </summary>
    /// <remarks>
    /// Optional since #4237: a caller whose password already lives in the
    /// secret manager sends <c>password_secret_id</c> instead, and exactly one of the
    /// two is required. Nothing is persisted either way — this endpoint opens a
    /// session and closes it — but the literal form means the password travels
    /// in a request body, and a console that only ever holds a secret id can now
    /// avoid that.
    /// </remarks>
    [JsonPropertyName("password")]
    public string? Password { get; init; }

    /// <summary>
    /// A <c>plaintext</c> Passe-Partout secret in **this** organization holding the
    /// password.
    /// </summary>
    /// <remarks>
    /// Deliberately a bare id and not a <c>{organization_id, secret_id}</c> pair: the
    /// organization is the route's, so this endpoint cannot express a read
    /// outside the caller's own tenant. The secret is still put through the
    /// admission gate ([<c>SecretUsage::PipelineImapProbePassword</c>]), so one member
    /// cannot dereference another's private secret by probing a mail server
    /// with it.
    /// </remarks>
    [JsonPropertyName("password_secret_id")]
    public Guid? PasswordSecretId { get; init; }

    /// <summary>The <c>port</c> property.</summary>
    [JsonPropertyName("port")]
    public required int Port { get; init; }

    /// <summary>The <c>use_tls</c> property.</summary>
    [JsonPropertyName("use_tls")]
    public bool? UseTls { get; init; }

    /// <summary>The <c>username</c> property.</summary>
    [JsonPropertyName("username")]
    public required string Username { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TestImapConnectionRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CaCert, other.CaCert)
        && global::Hyperfluid.Equality.Equal(Folder, other.Folder)
        && global::Hyperfluid.Equality.Equal(Host, other.Host)
        && global::Hyperfluid.Equality.Equal(Password, other.Password)
        && global::Hyperfluid.Equality.Equal(PasswordSecretId, other.PasswordSecretId)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(UseTls, other.UseTls)
        && global::Hyperfluid.Equality.Equal(Username, other.Username)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CaCert));
        hash.Add(global::Hyperfluid.Equality.Hash(Folder));
        hash.Add(global::Hyperfluid.Equality.Hash(Host));
        hash.Add(global::Hyperfluid.Equality.Hash(Password));
        hash.Add(global::Hyperfluid.Equality.Hash(PasswordSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(UseTls));
        hash.Add(global::Hyperfluid.Equality.Hash(Username));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
