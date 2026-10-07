// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How the user answered an opencode permission prompt. Mirrors opencode's
/// reply endpoint contract: <c>once</c> allows this single invocation, <c>always</c>
/// allows future invocations of the same action, <c>reject</c> denies it. Invalid
/// values are rejected at deserialize time so the BFF never forwards garbage.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PermissionReply>))]
public readonly partial record struct PermissionReply(string Value) : IStringEnum<PermissionReply>
{
    /// <summary><c>once</c></summary>
    public static PermissionReply Once { get; } = new("once");

    /// <summary><c>always</c></summary>
    public static PermissionReply Always { get; } = new("always");

    /// <summary><c>reject</c></summary>
    public static PermissionReply Reject { get; } = new("reject");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "once" or "always" or "reject";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>once</c></summary>
        public const string Once = "once";

        /// <summary><c>always</c></summary>
        public const string Always = "always";

        /// <summary><c>reject</c></summary>
        public const string Reject = "reject";
    }

    static PermissionReply IStringEnum<PermissionReply>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PermissionReply(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
