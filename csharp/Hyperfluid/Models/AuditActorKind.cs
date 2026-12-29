// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which kind of principal an audited <c>oauth_id</c> belongs to. <c>Platform</c> is a client the platform
/// created for its own components. <c>Unknown</c> is an id that matches no known principal, such as a
/// person the console has not recorded yet.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AuditActorKind>))]
public readonly partial record struct AuditActorKind(string Value) : IStringEnum<AuditActorKind>
{
    /// <summary><c>user</c></summary>
    public static AuditActorKind User { get; } = new("user");

    /// <summary><c>service_account</c></summary>
    public static AuditActorKind ServiceAccount { get; } = new("service_account");

    /// <summary><c>platform</c></summary>
    public static AuditActorKind Platform { get; } = new("platform");

    /// <summary><c>unknown</c></summary>
    public static AuditActorKind Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "user" or "service_account" or "platform" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>user</c></summary>
        public const string User = "user";

        /// <summary><c>service_account</c></summary>
        public const string ServiceAccount = "service_account";

        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static AuditActorKind IStringEnum<AuditActorKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AuditActorKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
