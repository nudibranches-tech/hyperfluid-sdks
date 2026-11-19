// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether a virtual machine's address is published and enforced.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VirtualMachineServiceState>))]
public readonly partial record struct VirtualMachineServiceState(string Value) : IStringEnum<VirtualMachineServiceState>
{
    /// <summary><c>NotRequired</c></summary>
    public static VirtualMachineServiceState NotRequired { get; } = new("NotRequired");

    /// <summary><c>Pending</c></summary>
    public static VirtualMachineServiceState Pending { get; } = new("Pending");

    /// <summary><c>Ready</c></summary>
    public static VirtualMachineServiceState Ready { get; } = new("Ready");

    /// <summary><c>NameConflict</c></summary>
    public static VirtualMachineServiceState NameConflict { get; } = new("NameConflict");

    /// <summary><c>InvalidName</c></summary>
    public static VirtualMachineServiceState InvalidName { get; } = new("InvalidName");

    /// <summary><c>ApplyFailed</c></summary>
    public static VirtualMachineServiceState ApplyFailed { get; } = new("ApplyFailed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "NotRequired" or "Pending" or "Ready" or "NameConflict" or "InvalidName" or "ApplyFailed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>NotRequired</c></summary>
        public const string NotRequired = "NotRequired";

        /// <summary><c>Pending</c></summary>
        public const string Pending = "Pending";

        /// <summary><c>Ready</c></summary>
        public const string Ready = "Ready";

        /// <summary><c>NameConflict</c></summary>
        public const string NameConflict = "NameConflict";

        /// <summary><c>InvalidName</c></summary>
        public const string InvalidName = "InvalidName";

        /// <summary><c>ApplyFailed</c></summary>
        public const string ApplyFailed = "ApplyFailed";
    }

    static VirtualMachineServiceState IStringEnum<VirtualMachineServiceState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VirtualMachineServiceState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
