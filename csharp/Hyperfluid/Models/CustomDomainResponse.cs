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
/// Combined spec + status for one <c>customDomains[]</c> entry, returned to the UI.
/// </summary>
public sealed partial record CustomDomainResponse
{
    /// <summary>
    /// Live TLS Secret backing the route (either user-provided or cert-manager-issued).
    /// </summary>
    [JsonPropertyName("certificate_secret_name")]
    public string? CertificateSecretName { get; init; }

    /// <summary>The <c>fqdn</c> property.</summary>
    [JsonPropertyName("fqdn")]
    public required string Fqdn { get; init; }

    /// <summary>
    /// Operator-supplied explanation for every non-<c>ready</c> state.
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>
    /// Addresses this FQDN currently resolves to, as last observed by the operator.
    /// Populated when the entry is stuck in <c>pendingDns</c>.
    /// </summary>
    [JsonPropertyName("observed_addresses")]
    public IReadOnlyList<string>? ObservedAddresses { get; init; }

    /// <summary>
    /// Per-domain lifecycle from <c>status.customDomains[]</c>. One of
    /// <c>pendingVerification</c>, <c>conflict</c>, <c>pendingDns</c>, <c>provisioning</c>, <c>ready</c>,
    /// <c>error</c>. <c>None</c> until the operator has reconciled this entry.
    /// </summary>
    [JsonPropertyName("state")]
    public string? State { get; init; }

    /// <summary>
    /// IPv4 address the user must point this FQDN at with an <c>A</c> record.
    /// </summary>
    [JsonPropertyName("target")]
    public string? Target { get; init; }

    /// <summary>
    /// <c>"acme"</c> or <c>"secret"</c>.
    /// </summary>
    [JsonPropertyName("tls_mode")]
    public required string TlsMode { get; init; }

    /// <summary>
    /// User-provided TLS Secret name when <c>tls_mode == "secret"</c>.
    /// </summary>
    [JsonPropertyName("tls_secret_name")]
    public string? TlsSecretName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CustomDomainResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CertificateSecretName, other.CertificateSecretName)
        && global::Hyperfluid.Equality.Equal(Fqdn, other.Fqdn)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(ObservedAddresses, other.ObservedAddresses)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(TlsMode, other.TlsMode)
        && global::Hyperfluid.Equality.Equal(TlsSecretName, other.TlsSecretName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CertificateSecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(Fqdn));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(ObservedAddresses));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(TlsMode));
        hash.Add(global::Hyperfluid.Equality.Hash(TlsSecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
