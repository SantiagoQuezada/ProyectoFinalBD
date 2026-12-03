USE [master]
GO
/****** Object:  Database [AcadDB_SACX0001_CKHA0001]    Script Date: 11/24/2026 10:01:19 PM ******/
CREATE DATABASE [AcadDB_SACX0001_CKHA0001]
 CONTAINMENT = NONE
 ON  PRIMARY 
( NAME = N'AcadDBSacx0001', FILENAME = N'C:\Program Files\Microsoft SQL Server\MSSQL17.MSSQLSERVER\MSSQL\DATA\AcadDBSacx0001.mdf' , SIZE = 8192KB , MAXSIZE = UNLIMITED, FILEGROWTH = 65536KB )
 LOG ON 
( NAME = N'AcadDBSacx0001_log', FILENAME = N'C:\Program Files\Microsoft SQL Server\MSSQL17.MSSQLSERVER\MSSQL\DATA\AcadDBSacx0001_log.ldf' , SIZE = 8192KB , MAXSIZE = 2048GB , FILEGROWTH = 65536KB )
 WITH CATALOG_COLLATION = DATABASE_DEFAULT, LEDGER = OFF
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET COMPATIBILITY_LEVEL = 170
GO
IF (1 = FULLTEXTSERVICEPROPERTY('IsFullTextInstalled'))
begin
EXEC [AcadDB_SACX0001_CKHA0001].[dbo].[sp_fulltext_database] @action = 'enable'
end
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET ANSI_NULL_DEFAULT OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET ANSI_NULLS OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET ANSI_PADDING OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET ANSI_WARNINGS OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET ARITHABORT OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET AUTO_CLOSE OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET AUTO_SHRINK OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET AUTO_UPDATE_STATISTICS ON 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET CURSOR_CLOSE_ON_COMMIT OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET CURSOR_DEFAULT  GLOBAL 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET CONCAT_NULL_YIELDS_NULL OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET NUMERIC_ROUNDABORT OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET QUOTED_IDENTIFIER OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET RECURSIVE_TRIGGERS OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET  ENABLE_BROKER 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET AUTO_UPDATE_STATISTICS_ASYNC OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET DATE_CORRELATION_OPTIMIZATION OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET TRUSTWORTHY OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET ALLOW_SNAPSHOT_ISOLATION OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET PARAMETERIZATION SIMPLE 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET READ_COMMITTED_SNAPSHOT OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET HONOR_BROKER_PRIORITY OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET RECOVERY FULL 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET  MULTI_USER 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET PAGE_VERIFY CHECKSUM  
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET DB_CHAINING OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET FILESTREAM( NON_TRANSACTED_ACCESS = OFF ) 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET TARGET_RECOVERY_TIME = 60 SECONDS 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET DELAYED_DURABILITY = DISABLED 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET OPTIMIZED_LOCKING = OFF 
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET ACCELERATED_DATABASE_RECOVERY = OFF  
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET QUERY_STORE = ON
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET QUERY_STORE (OPERATION_MODE = READ_WRITE, CLEANUP_POLICY = (STALE_QUERY_THRESHOLD_DAYS = 30), DATA_FLUSH_INTERVAL_SECONDS = 900, INTERVAL_LENGTH_MINUTES = 60, MAX_STORAGE_SIZE_MB = 1000, QUERY_CAPTURE_MODE = AUTO, SIZE_BASED_CLEANUP_MODE = AUTO, MAX_PLANS_PER_QUERY = 200, WAIT_STATS_CAPTURE_MODE = ON)
GO
USE [AcadDB_SACX0001_CKHA0001]
GO
/****** Object:  Table [dbo].[Asignatura]    Script Date: 11/24/2026 10:01:19 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Asignatura](
	[CodigoAsignatura] [char](8) NOT NULL,
	[Nombre] [varchar](30) NOT NULL,
	[Creditos] [tinyint] NOT NULL,
	[HorasTeoricas] [tinyint] NOT NULL,
	[HorasPracticas] [tinyint] NOT NULL,
 CONSTRAINT [PK_Asignatura] PRIMARY KEY CLUSTERED 
(
	[CodigoAsignatura] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[Carrera]    Script Date: 11/24/2026 10:01:20 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Carrera](
	[IdCarrera] [char](5) NOT NULL,
	[Nombre] [varchar](80) NOT NULL,
 CONSTRAINT [PK_Carrera] PRIMARY KEY CLUSTERED 
(
	[IdCarrera] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[CategoriaPago]    Script Date: 11/24/2026 10:01:20 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[CategoriaPago](
	[IdCategoriaPago] [char](3) NOT NULL,
	[Descripcion] [varchar](80) NOT NULL,
 CONSTRAINT [PK_CategoriaPago] PRIMARY KEY CLUSTERED 
(
	[IdCategoriaPago] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[DiaSemana]    Script Date: 11/24/2026 10:01:20 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[DiaSemana](
	[Dia] [tinyint] NOT NULL,
	[Descripcion] [varchar](9) NOT NULL,
	[NombreCorto] [char](2) NOT NULL,
 CONSTRAINT [PK_DiaSemana] PRIMARY KEY CLUSTERED 
(
	[Dia] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[Estudiante]    Script Date: 11/24/2026 10:01:20 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Estudiante](
	[IdEstudiante] [char](8) NOT NULL,
	[Nombre] [varchar](25) NOT NULL,
	[Apellido] [varchar](20) NOT NULL,
	[IdCarrera] [char](5) NOT NULL,
	[IdCategoriaPago] [char](3) NOT NULL,
	[IdNacionalidad] [char](3) NOT NULL,
	[Direccion] [varchar](200) NULL,
	[Activo] [bit] NOT NULL,
 CONSTRAINT [PK_Estudiante] PRIMARY KEY CLUSTERED 
(
	[IdEstudiante] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[Grupo]    Script Date: 11/24/2026 10:01:20 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Grupo](
	[CodigoPeriodo] [char](10) NOT NULL,
	[CodigoAsignatura] [char](8) NOT NULL,
	[NumeroGrupo] [char](4) NOT NULL,
	[Cupo] [int] NOT NULL,
	[Horario] [varchar](60) NULL,
 CONSTRAINT [PK_Grupo] PRIMARY KEY CLUSTERED 
(
	[CodigoPeriodo] ASC,
	[CodigoAsignatura] ASC,
	[NumeroGrupo] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[GrupoInscrito]    Script Date: 11/24/2026 10:01:20 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[GrupoInscrito](
	[CodigoPeriodo] [char](10) NOT NULL,
	[IdEstudiante] [char](8) NOT NULL,
	[CodigoAsignatura] [char](8) NOT NULL,
	[NumeroGrupo] [char](4) NOT NULL,
 CONSTRAINT [PK_GrupoInscrito] PRIMARY KEY CLUSTERED 
(
	[CodigoPeriodo] ASC,
	[IdEstudiante] ASC,
	[CodigoAsignatura] ASC,
	[NumeroGrupo] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[HorarioGrupo]    Script Date: 11/24/2026 10:01:20 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[HorarioGrupo](
	[CodigoPeriodo] [char](10) NOT NULL,
	[CodigoAsignatura] [char](8) NOT NULL,
	[NumeroGrupo] [char](4) NOT NULL,
	[Dia] [tinyint] NOT NULL,
	[HoraInicio] [time](7) NOT NULL,
	[HoraFin] [time](7) NOT NULL,
 CONSTRAINT [PK_HorarioGrupo] PRIMARY KEY CLUSTERED 
(
	[CodigoPeriodo] ASC,
	[CodigoAsignatura] ASC,
	[NumeroGrupo] ASC,
	[Dia] ASC,
	[HoraInicio] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[Inscripcion]    Script Date: 11/24/2026 10:01:20 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Inscripcion](
	[CodigoPeriodo] [char](10) NOT NULL,
	[IdEstudiante] [char](8) NOT NULL,
	[FechaInscripcion] [date] NOT NULL,
 CONSTRAINT [PK_Inscripcion] PRIMARY KEY CLUSTERED 
(
	[CodigoPeriodo] ASC,
	[IdEstudiante] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[Nacionalidad]    Script Date: 11/24/2026 10:01:20 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Nacionalidad](
	[IdNacionalidad] [char](3) NOT NULL,
	[Nombre] [varchar](30) NOT NULL,
 CONSTRAINT [PK_Nacionalidad] PRIMARY KEY CLUSTERED 
(
	[IdNacionalidad] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[PeriodoAcademico]    Script Date: 11/24/2026 10:01:20 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[PeriodoAcademico](
	[CodigoPeriodo] [char](10) NOT NULL,
	[Descripcion] [varchar](25) NOT NULL,
	[FechaLimitePrematricula] [date] NOT NULL,
	[FechaLimiteRetiro] [date] NOT NULL,
	[FechaLimiteCalificaciones] [date] NOT NULL,
 CONSTRAINT [PK_PeriodoAcademico] PRIMARY KEY CLUSTERED 
(
	[CodigoPeriodo] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'ADM101  ', N'Administracion I', 3, 3, 0)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'BD101   ', N'Bases de Datos', 4, 3, 2)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'CON101  ', N'Contabilidad I', 3, 3, 0)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'ECO101  ', N'Economia I', 3, 3, 0)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'EST201  ', N'Estadistica', 3, 3, 0)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'ETI101  ', N'Etica Profesional', 2, 2, 0)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'FIS101  ', N'Fisica I', 4, 3, 2)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'FIS201  ', N'Fisica II', 4, 3, 2)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'HUM101  ', N'Humanidades', 2, 2, 0)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'ICC101  ', N'Programacion I', 4, 3, 2)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'ICC201  ', N'Programacion II', 4, 3, 2)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'ICC301  ', N'Estructuras de Datos', 4, 3, 2)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'ICC302  ', N'Algoritmos', 4, 3, 2)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'ICC331  ', N'Sistemas Operativos', 4, 3, 2)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'ICC401  ', N'Ingenieria de Software', 4, 4, 0)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'ING101  ', N'Ingles I', 3, 3, 0)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'MAT101  ', N'Calculo I', 4, 4, 0)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'MAT201  ', N'Calculo II', 4, 4, 0)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'PRU100  ', N'Asignatura de Prueba', 3, 2, 2)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'QUI101  ', N'Quimica General', 3, 2, 2)
GO
INSERT [dbo].[Asignatura] ([CodigoAsignatura], [Nombre], [Creditos], [HorasTeoricas], [HorasPracticas]) VALUES (N'RED201  ', N'Redes I', 4, 3, 2)
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0001', N'Ingenieria en Ciencias de la Computacion')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0002', N'Ingenieria Industrial')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0003', N'Ingenieria Civil')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0004', N'Ingenieria Electrica')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0005', N'Ingenieria Mecatronica')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0006', N'Administracion de Empresas')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0007', N'Contabilidad')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0008', N'Medicina')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0009', N'Arquitectura')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0010', N'Psicologia')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0011', N'Derecho')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0012', N'Enfermería')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0013', N'Odontología')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0014', N'Mercadeo')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0015', N'Comunicación Social')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0016', N'Diseño Gráfico')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0017', N'Ingeniería Ambiental')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0018', N'Economía')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0019', N'Educación')
GO
INSERT [dbo].[Carrera] ([IdCarrera], [Nombre]) VALUES (N'C0020', N'Gestión Financiera')
GO
INSERT [dbo].[CategoriaPago] ([IdCategoriaPago], [Descripcion]) VALUES (N'P01', N'Pago regular')
GO
INSERT [dbo].[CategoriaPago] ([IdCategoriaPago], [Descripcion]) VALUES (N'P02', N'Beca parcial')
GO
INSERT [dbo].[CategoriaPago] ([IdCategoriaPago], [Descripcion]) VALUES (N'P03', N'Beca completa')
GO
INSERT [dbo].[CategoriaPago] ([IdCategoriaPago], [Descripcion]) VALUES (N'P04', N'Convenio institucional')
GO
INSERT [dbo].[CategoriaPago] ([IdCategoriaPago], [Descripcion]) VALUES (N'P05', N'Descuento especial')
GO
INSERT [dbo].[DiaSemana] ([Dia], [Descripcion], [NombreCorto]) VALUES (1, N'Lunes', N'Lu')
GO
INSERT [dbo].[DiaSemana] ([Dia], [Descripcion], [NombreCorto]) VALUES (2, N'Martes', N'Ma')
GO
INSERT [dbo].[DiaSemana] ([Dia], [Descripcion], [NombreCorto]) VALUES (3, N'Miercoles', N'Mi')
GO
INSERT [dbo].[DiaSemana] ([Dia], [Descripcion], [NombreCorto]) VALUES (4, N'Jueves', N'Ju')
GO
INSERT [dbo].[DiaSemana] ([Dia], [Descripcion], [NombreCorto]) VALUES (5, N'Viernes', N'Vi')
GO
INSERT [dbo].[DiaSemana] ([Dia], [Descripcion], [NombreCorto]) VALUES (6, N'Sabado', N'Sa')
GO
INSERT [dbo].[DiaSemana] ([Dia], [Descripcion], [NombreCorto]) VALUES (7, N'Domingo', N'Do')
GO
INSERT [dbo].[Estudiante] ([IdEstudiante], [Nombre], [Apellido], [IdCarrera], [IdCategoriaPago], [IdNacionalidad], [Direccion], [Activo]) VALUES (N'00000001', N'Estudiante 01', N'Demostracion', N'C0001', N'P01', N'N01', NULL, 1)
GO
INSERT [dbo].[Estudiante] ([IdEstudiante], [Nombre], [Apellido], [IdCarrera], [IdCategoriaPago], [IdNacionalidad], [Direccion], [Activo]) VALUES (N'00000002', N'Estudiante 02', N'Demostracion', N'C0002', N'P02', N'N01', NULL, 1)
GO
INSERT [dbo].[Estudiante] ([IdEstudiante], [Nombre], [Apellido], [IdCarrera], [IdCategoriaPago], [IdNacionalidad], [Direccion], [Activo]) VALUES (N'00000003', N'Estudiante 03', N'Demostracion', N'C0003', N'P03', N'N01', NULL, 1)
GO
INSERT [dbo].[Estudiante] ([IdEstudiante], [Nombre], [Apellido], [IdCarrera], [IdCategoriaPago], [IdNacionalidad], [Direccion], [Activo]) VALUES (N'00000004', N'Estudiante 04', N'Demostracion', N'C0004', N'P04', N'N09', NULL, 1)
GO
INSERT [dbo].[Estudiante] ([IdEstudiante], [Nombre], [Apellido], [IdCarrera], [IdCategoriaPago], [IdNacionalidad], [Direccion], [Activo]) VALUES (N'00000005', N'Estudiante 05', N'Demostracion', N'C0005', N'P05', N'N01', NULL, 1)
GO
INSERT [dbo].[Estudiante] ([IdEstudiante], [Nombre], [Apellido], [IdCarrera], [IdCategoriaPago], [IdNacionalidad], [Direccion], [Activo]) VALUES (N'00000006', N'Estudiante 06', N'Demostracion', N'C0006', N'P01', N'N01', NULL, 0)
GO
INSERT [dbo].[Estudiante] ([IdEstudiante], [Nombre], [Apellido], [IdCarrera], [IdCategoriaPago], [IdNacionalidad], [Direccion], [Activo]) VALUES (N'00000007', N'Estudiante 07', N'Demostracion', N'C0007', N'P02', N'N01', NULL, 1)
GO
INSERT [dbo].[Estudiante] ([IdEstudiante], [Nombre], [Apellido], [IdCarrera], [IdCategoriaPago], [IdNacionalidad], [Direccion], [Activo]) VALUES (N'00000008', N'Estudiante 08', N'Demostracion', N'C0008', N'P03', N'N01', NULL, 1)
GO
INSERT [dbo].[Estudiante] ([IdEstudiante], [Nombre], [Apellido], [IdCarrera], [IdCategoriaPago], [IdNacionalidad], [Direccion], [Activo]) VALUES (N'00000009', N'Estudiante 09', N'Demostracion', N'C0009', N'P04', N'N01', NULL, 1)
GO
INSERT [dbo].[Estudiante] ([IdEstudiante], [Nombre], [Apellido], [IdCarrera], [IdCategoriaPago], [IdNacionalidad], [Direccion], [Activo]) VALUES (N'00000011', N'Estudiante 10', N'Demostracion', N'C0006', N'P02', N'N10', NULL, 1)
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-2    ', N'ADM101  ', N'0001', 8, N'14-16 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-2    ', N'CON101  ', N'0001', 8, N'16-18 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-2    ', N'MAT201  ', N'0001', 8, N'8-10 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-2    ', N'QUI101  ', N'0001', 8, N'12-14 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-2    ', N'RED201  ', N'0001', 8, N'10-12 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-3    ', N'FIS101  ', N'0001', 8, N'14-16 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-3    ', N'FIS101  ', N'0002', 8, N'14-16 MaJu')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-3    ', N'ICC101  ', N'0001', 2, N'8-10 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-3    ', N'ICC101  ', N'0002', 8, N'8-10 MaJu')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-3    ', N'ICC201  ', N'0001', 8, N'12-14 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-3    ', N'ICC201  ', N'0002', 8, N'12-14 MaJu')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-3    ', N'ING101  ', N'0001', 8, N'16-18 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-3    ', N'ING101  ', N'0002', 8, N'16-18 MaJu')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-3    ', N'MAT101  ', N'0001', 8, N'10-12 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2026-3    ', N'MAT101  ', N'0002', 8, N'10-12 MaJu')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2027-1    ', N'BD101   ', N'0001', 8, N'16-18 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2027-1    ', N'BD101   ', N'0002', 8, N'16-18 MaJu')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2027-1    ', N'EST201  ', N'0001', 8, N'14-16 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2027-1    ', N'EST201  ', N'0002', 8, N'14-16 MaJu')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2027-1    ', N'ICC301  ', N'0001', 2, N'8-10 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2027-1    ', N'ICC301  ', N'0002', 8, N'8-10 MaJu')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2027-1    ', N'ICC331  ', N'0001', 8, N'10-12 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2027-1    ', N'ICC331  ', N'0002', 8, N'10-12 MaJu')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2027-1    ', N'ICC401  ', N'0001', 8, N'12-14 LuMi')
GO
INSERT [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Cupo], [Horario]) VALUES (N'2027-1    ', N'ICC401  ', N'0002', 8, N'12-14 MaJu')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000001', N'ICC101  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000001', N'ICC201  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000001', N'MAT101  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000002', N'ICC101  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000002', N'ICC201  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000002', N'MAT101  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000003', N'ICC101  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000003', N'ICC201  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000003', N'MAT101  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000004', N'ICC101  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000004', N'ICC201  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000004', N'MAT101  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000005', N'ICC101  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000005', N'ICC201  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2026-3    ', N'00000005', N'MAT101  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000001', N'BD101   ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000001', N'EST201  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000001', N'ICC301  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000001', N'ICC331  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000001', N'ICC401  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000002', N'ICC301  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000002', N'ICC331  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000002', N'ICC401  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000003', N'ICC301  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000003', N'ICC331  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000003', N'ICC401  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000004', N'ICC301  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000004', N'ICC331  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000004', N'ICC401  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000005', N'ICC301  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000005', N'ICC331  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000005', N'ICC401  ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000011', N'BD101   ', N'0001')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000011', N'ICC301  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000011', N'ICC331  ', N'0002')
GO
INSERT [dbo].[GrupoInscrito] ([CodigoPeriodo], [IdEstudiante], [CodigoAsignatura], [NumeroGrupo]) VALUES (N'2027-1    ', N'00000011', N'ICC401  ', N'0001')
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-2    ', N'ADM101  ', N'0001', 1, CAST(N'14:00:00' AS Time), CAST(N'16:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-2    ', N'ADM101  ', N'0001', 3, CAST(N'14:00:00' AS Time), CAST(N'16:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-2    ', N'CON101  ', N'0001', 1, CAST(N'16:00:00' AS Time), CAST(N'18:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-2    ', N'CON101  ', N'0001', 3, CAST(N'16:00:00' AS Time), CAST(N'18:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-2    ', N'MAT201  ', N'0001', 1, CAST(N'08:00:00' AS Time), CAST(N'10:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-2    ', N'MAT201  ', N'0001', 3, CAST(N'08:00:00' AS Time), CAST(N'10:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-2    ', N'QUI101  ', N'0001', 1, CAST(N'12:00:00' AS Time), CAST(N'14:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-2    ', N'QUI101  ', N'0001', 3, CAST(N'12:00:00' AS Time), CAST(N'14:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-2    ', N'RED201  ', N'0001', 1, CAST(N'10:00:00' AS Time), CAST(N'12:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-2    ', N'RED201  ', N'0001', 3, CAST(N'10:00:00' AS Time), CAST(N'12:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'FIS101  ', N'0001', 1, CAST(N'14:00:00' AS Time), CAST(N'16:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'FIS101  ', N'0001', 3, CAST(N'14:00:00' AS Time), CAST(N'16:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'FIS101  ', N'0002', 2, CAST(N'14:00:00' AS Time), CAST(N'16:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'FIS101  ', N'0002', 4, CAST(N'14:00:00' AS Time), CAST(N'16:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'ICC101  ', N'0001', 1, CAST(N'08:00:00' AS Time), CAST(N'10:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'ICC101  ', N'0001', 3, CAST(N'08:00:00' AS Time), CAST(N'10:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'ICC101  ', N'0002', 2, CAST(N'08:00:00' AS Time), CAST(N'10:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'ICC101  ', N'0002', 4, CAST(N'08:00:00' AS Time), CAST(N'10:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'ICC201  ', N'0001', 1, CAST(N'12:00:00' AS Time), CAST(N'14:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'ICC201  ', N'0001', 3, CAST(N'12:00:00' AS Time), CAST(N'14:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'ICC201  ', N'0002', 2, CAST(N'12:00:00' AS Time), CAST(N'14:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'ICC201  ', N'0002', 4, CAST(N'12:00:00' AS Time), CAST(N'14:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'ING101  ', N'0001', 1, CAST(N'16:00:00' AS Time), CAST(N'18:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'ING101  ', N'0001', 3, CAST(N'16:00:00' AS Time), CAST(N'18:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'ING101  ', N'0002', 2, CAST(N'16:00:00' AS Time), CAST(N'18:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'ING101  ', N'0002', 4, CAST(N'16:00:00' AS Time), CAST(N'18:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'MAT101  ', N'0001', 1, CAST(N'10:00:00' AS Time), CAST(N'12:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'MAT101  ', N'0001', 3, CAST(N'10:00:00' AS Time), CAST(N'12:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'MAT101  ', N'0002', 2, CAST(N'10:00:00' AS Time), CAST(N'12:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2026-3    ', N'MAT101  ', N'0002', 4, CAST(N'10:00:00' AS Time), CAST(N'12:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'BD101   ', N'0001', 1, CAST(N'16:00:00' AS Time), CAST(N'18:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'BD101   ', N'0001', 3, CAST(N'16:00:00' AS Time), CAST(N'18:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'BD101   ', N'0002', 2, CAST(N'16:00:00' AS Time), CAST(N'18:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'BD101   ', N'0002', 4, CAST(N'16:00:00' AS Time), CAST(N'18:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'EST201  ', N'0001', 1, CAST(N'14:00:00' AS Time), CAST(N'16:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'EST201  ', N'0001', 3, CAST(N'14:00:00' AS Time), CAST(N'16:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'EST201  ', N'0002', 2, CAST(N'14:00:00' AS Time), CAST(N'16:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'EST201  ', N'0002', 4, CAST(N'14:00:00' AS Time), CAST(N'16:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'ICC301  ', N'0001', 1, CAST(N'08:00:00' AS Time), CAST(N'10:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'ICC301  ', N'0001', 3, CAST(N'08:00:00' AS Time), CAST(N'10:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'ICC301  ', N'0002', 2, CAST(N'08:00:00' AS Time), CAST(N'10:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'ICC301  ', N'0002', 4, CAST(N'08:00:00' AS Time), CAST(N'10:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'ICC331  ', N'0001', 1, CAST(N'10:00:00' AS Time), CAST(N'12:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'ICC331  ', N'0001', 3, CAST(N'10:00:00' AS Time), CAST(N'12:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'ICC331  ', N'0002', 2, CAST(N'10:00:00' AS Time), CAST(N'12:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'ICC331  ', N'0002', 4, CAST(N'10:00:00' AS Time), CAST(N'12:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'ICC401  ', N'0001', 1, CAST(N'12:00:00' AS Time), CAST(N'14:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'ICC401  ', N'0001', 3, CAST(N'12:00:00' AS Time), CAST(N'14:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'ICC401  ', N'0002', 2, CAST(N'12:00:00' AS Time), CAST(N'14:00:00' AS Time))
GO
INSERT [dbo].[HorarioGrupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo], [Dia], [HoraInicio], [HoraFin]) VALUES (N'2027-1    ', N'ICC401  ', N'0002', 4, CAST(N'12:00:00' AS Time), CAST(N'14:00:00' AS Time))
GO
INSERT [dbo].[Inscripcion] ([CodigoPeriodo], [IdEstudiante], [FechaInscripcion]) VALUES (N'2026-3    ', N'00000001', CAST(N'2026-09-07' AS Date))
GO
INSERT [dbo].[Inscripcion] ([CodigoPeriodo], [IdEstudiante], [FechaInscripcion]) VALUES (N'2026-3    ', N'00000002', CAST(N'2026-09-07' AS Date))
GO
INSERT [dbo].[Inscripcion] ([CodigoPeriodo], [IdEstudiante], [FechaInscripcion]) VALUES (N'2026-3    ', N'00000003', CAST(N'2026-09-07' AS Date))
GO
INSERT [dbo].[Inscripcion] ([CodigoPeriodo], [IdEstudiante], [FechaInscripcion]) VALUES (N'2026-3    ', N'00000004', CAST(N'2026-09-07' AS Date))
GO
INSERT [dbo].[Inscripcion] ([CodigoPeriodo], [IdEstudiante], [FechaInscripcion]) VALUES (N'2026-3    ', N'00000005', CAST(N'2026-09-07' AS Date))
GO
INSERT [dbo].[Inscripcion] ([CodigoPeriodo], [IdEstudiante], [FechaInscripcion]) VALUES (N'2027-1    ', N'00000001', CAST(N'2027-01-11' AS Date))
GO
INSERT [dbo].[Inscripcion] ([CodigoPeriodo], [IdEstudiante], [FechaInscripcion]) VALUES (N'2027-1    ', N'00000002', CAST(N'2027-01-11' AS Date))
GO
INSERT [dbo].[Inscripcion] ([CodigoPeriodo], [IdEstudiante], [FechaInscripcion]) VALUES (N'2027-1    ', N'00000003', CAST(N'2027-01-11' AS Date))
GO
INSERT [dbo].[Inscripcion] ([CodigoPeriodo], [IdEstudiante], [FechaInscripcion]) VALUES (N'2027-1    ', N'00000004', CAST(N'2027-01-11' AS Date))
GO
INSERT [dbo].[Inscripcion] ([CodigoPeriodo], [IdEstudiante], [FechaInscripcion]) VALUES (N'2027-1    ', N'00000005', CAST(N'2027-01-11' AS Date))
GO
INSERT [dbo].[Inscripcion] ([CodigoPeriodo], [IdEstudiante], [FechaInscripcion]) VALUES (N'2027-1    ', N'00000011', CAST(N'2026-11-23' AS Date))
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N01', N'Dominicana')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N02', N'Haitiana')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N03', N'Estadounidense')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N04', N'Venezolana')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N05', N'Colombiana')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N06', N'Mexicana')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N07', N'Cubana')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N08', N'Puertorriquena')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N09', N'Espanola')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N10', N'Canadiense')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N11', N'Argentina')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N12', N'Brasileña')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N13', N'Chilena')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N14', N'Peruana')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N15', N'Ecuatoriana')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N16', N'Panameña')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N17', N'Costarricense')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N18', N'Hondureña')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N19', N'Guatemalteca')
GO
INSERT [dbo].[Nacionalidad] ([IdNacionalidad], [Nombre]) VALUES (N'N20', N'Francesa')
GO
INSERT [dbo].[PeriodoAcademico] ([CodigoPeriodo], [Descripcion], [FechaLimitePrematricula], [FechaLimiteRetiro], [FechaLimiteCalificaciones]) VALUES (N'2026-2    ', N'Mayo - Agosto 2026', CAST(N'2026-05-08' AS Date), CAST(N'2026-07-10' AS Date), CAST(N'2026-08-28' AS Date))
GO
INSERT [dbo].[PeriodoAcademico] ([CodigoPeriodo], [Descripcion], [FechaLimitePrematricula], [FechaLimiteRetiro], [FechaLimiteCalificaciones]) VALUES (N'2026-3    ', N'Septiembre - Diciembre', CAST(N'2026-09-04' AS Date), CAST(N'2026-11-06' AS Date), CAST(N'2026-12-20' AS Date))
GO
INSERT [dbo].[PeriodoAcademico] ([CodigoPeriodo], [Descripcion], [FechaLimitePrematricula], [FechaLimiteRetiro], [FechaLimiteCalificaciones]) VALUES (N'2027-1    ', N'Enero - Abril 2027', CAST(N'2027-01-08' AS Date), CAST(N'2027-03-05' AS Date), CAST(N'2027-04-30' AS Date))
GO
ALTER TABLE [dbo].[Estudiante] ADD  CONSTRAINT [DF_Estudiante_Activo]  DEFAULT ((1)) FOR [Activo]
GO
ALTER TABLE [dbo].[Estudiante]  WITH CHECK ADD  CONSTRAINT [FK_Estudiante_Carrera] FOREIGN KEY([IdCarrera])
REFERENCES [dbo].[Carrera] ([IdCarrera])
GO
ALTER TABLE [dbo].[Estudiante] CHECK CONSTRAINT [FK_Estudiante_Carrera]
GO
ALTER TABLE [dbo].[Estudiante]  WITH CHECK ADD  CONSTRAINT [FK_Estudiante_CategoriaPago] FOREIGN KEY([IdCategoriaPago])
REFERENCES [dbo].[CategoriaPago] ([IdCategoriaPago])
GO
ALTER TABLE [dbo].[Estudiante] CHECK CONSTRAINT [FK_Estudiante_CategoriaPago]
GO
ALTER TABLE [dbo].[Estudiante]  WITH CHECK ADD  CONSTRAINT [FK_Estudiante_Nacionalidad] FOREIGN KEY([IdNacionalidad])
REFERENCES [dbo].[Nacionalidad] ([IdNacionalidad])
GO
ALTER TABLE [dbo].[Estudiante] CHECK CONSTRAINT [FK_Estudiante_Nacionalidad]
GO
ALTER TABLE [dbo].[Grupo]  WITH CHECK ADD  CONSTRAINT [FK_Grupo_Asignatura] FOREIGN KEY([CodigoAsignatura])
REFERENCES [dbo].[Asignatura] ([CodigoAsignatura])
GO
ALTER TABLE [dbo].[Grupo] CHECK CONSTRAINT [FK_Grupo_Asignatura]
GO
ALTER TABLE [dbo].[Grupo]  WITH CHECK ADD  CONSTRAINT [FK_Grupo_Periodo] FOREIGN KEY([CodigoPeriodo])
REFERENCES [dbo].[PeriodoAcademico] ([CodigoPeriodo])
GO
ALTER TABLE [dbo].[Grupo] CHECK CONSTRAINT [FK_Grupo_Periodo]
GO
ALTER TABLE [dbo].[GrupoInscrito]  WITH CHECK ADD  CONSTRAINT [FK_GrupoInscrito_Grupo] FOREIGN KEY([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo])
REFERENCES [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo])
GO
ALTER TABLE [dbo].[GrupoInscrito] CHECK CONSTRAINT [FK_GrupoInscrito_Grupo]
GO
ALTER TABLE [dbo].[GrupoInscrito]  WITH CHECK ADD  CONSTRAINT [FK_GrupoInscrito_Inscripcion] FOREIGN KEY([CodigoPeriodo], [IdEstudiante])
REFERENCES [dbo].[Inscripcion] ([CodigoPeriodo], [IdEstudiante])
GO
ALTER TABLE [dbo].[GrupoInscrito] CHECK CONSTRAINT [FK_GrupoInscrito_Inscripcion]
GO
ALTER TABLE [dbo].[HorarioGrupo]  WITH CHECK ADD  CONSTRAINT [FK_HorarioGrupo_Dia] FOREIGN KEY([Dia])
REFERENCES [dbo].[DiaSemana] ([Dia])
GO
ALTER TABLE [dbo].[HorarioGrupo] CHECK CONSTRAINT [FK_HorarioGrupo_Dia]
GO
ALTER TABLE [dbo].[HorarioGrupo]  WITH CHECK ADD  CONSTRAINT [FK_HorarioGrupo_Grupo] FOREIGN KEY([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo])
REFERENCES [dbo].[Grupo] ([CodigoPeriodo], [CodigoAsignatura], [NumeroGrupo])
GO
ALTER TABLE [dbo].[HorarioGrupo] CHECK CONSTRAINT [FK_HorarioGrupo_Grupo]
GO
ALTER TABLE [dbo].[Inscripcion]  WITH CHECK ADD  CONSTRAINT [FK_Inscripcion_Estudiante] FOREIGN KEY([IdEstudiante])
REFERENCES [dbo].[Estudiante] ([IdEstudiante])
GO
ALTER TABLE [dbo].[Inscripcion] CHECK CONSTRAINT [FK_Inscripcion_Estudiante]
GO
ALTER TABLE [dbo].[Inscripcion]  WITH CHECK ADD  CONSTRAINT [FK_Inscripcion_Periodo] FOREIGN KEY([CodigoPeriodo])
REFERENCES [dbo].[PeriodoAcademico] ([CodigoPeriodo])
GO
ALTER TABLE [dbo].[Inscripcion] CHECK CONSTRAINT [FK_Inscripcion_Periodo]
GO
/****** Object:  StoredProcedure [dbo].[sp_HorarioEstudiante]    Script Date: 11/24/2026 10:01:20 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO

-- Practica 07: horario cuadriculado de un estudiante.
-- Se utiliza la estructura de la asignacion final (Inscripcion y GrupoInscrito).
CREATE   PROCEDURE [dbo].[sp_HorarioEstudiante]
    @IdEstudiante CHAR(8),
    @CodigoPeriodo CHAR(10)
AS
BEGIN
    SET NOCOUNT ON;

    IF NOT EXISTS (SELECT 1 FROM Estudiante WHERE IdEstudiante = @IdEstudiante)
    BEGIN
        RAISERROR('El estudiante no existe.', 16, 1);
        RETURN;
    END;

    IF NOT EXISTS (SELECT 1 FROM PeriodoAcademico WHERE CodigoPeriodo = @CodigoPeriodo)
    BEGIN
        RAISERROR('El periodo academico no existe.', 16, 1);
        RETURN;
    END;

    -- Resultado 1: datos del estudiante y del periodo.
    SELECT
        e.IdEstudiante,
        RTRIM(e.Nombre) + ' ' + RTRIM(e.Apellido) AS Estudiante,
        c.Nombre AS Carrera,
        p.CodigoPeriodo,
        p.Descripcion AS Periodo
    FROM Estudiante e
    INNER JOIN Carrera c ON e.IdCarrera = c.IdCarrera
    INNER JOIN PeriodoAcademico p ON p.CodigoPeriodo = @CodigoPeriodo
    WHERE e.IdEstudiante = @IdEstudiante;

    -- Resultado 2: horario de lunes a sabado, una fila por hora.
    ;WITH Horas AS (
        SELECT 7 AS Hora
        UNION ALL
        SELECT Hora + 1
        FROM Horas
        WHERE Hora < 22
    ),
    Clases AS (
        SELECT
            h.Dia,
            h.HoraInicio,
            h.HoraFin,
            RTRIM(gi.CodigoAsignatura) + '-' + RTRIM(gi.NumeroGrupo) AS AsignaturaGrupo
        FROM GrupoInscrito gi
        INNER JOIN HorarioGrupo h
            ON gi.CodigoPeriodo = h.CodigoPeriodo
            AND gi.CodigoAsignatura = h.CodigoAsignatura
            AND gi.NumeroGrupo = h.NumeroGrupo
        WHERE gi.IdEstudiante = @IdEstudiante
          AND gi.CodigoPeriodo = @CodigoPeriodo
    )
    SELECT
        RIGHT('0' + CAST(ho.Hora AS VARCHAR(2)), 2) + ':00' AS [Hora/Dia],
        ISNULL(MAX(CASE WHEN cl.Dia = 1 THEN cl.AsignaturaGrupo END), '') AS Lunes,
        ISNULL(MAX(CASE WHEN cl.Dia = 2 THEN cl.AsignaturaGrupo END), '') AS Martes,
        ISNULL(MAX(CASE WHEN cl.Dia = 3 THEN cl.AsignaturaGrupo END), '') AS Miercoles,
        ISNULL(MAX(CASE WHEN cl.Dia = 4 THEN cl.AsignaturaGrupo END), '') AS Jueves,
        ISNULL(MAX(CASE WHEN cl.Dia = 5 THEN cl.AsignaturaGrupo END), '') AS Viernes,
        ISNULL(MAX(CASE WHEN cl.Dia = 6 THEN cl.AsignaturaGrupo END), '') AS Sabado
    FROM Horas ho
    LEFT JOIN Clases cl
        ON cl.HoraInicio <= TIMEFROMPARTS(ho.Hora, 0, 0, 0, 0)
       AND cl.HoraFin > TIMEFROMPARTS(ho.Hora, 0, 0, 0, 0)
    GROUP BY ho.Hora
    ORDER BY ho.Hora;
END;

GO
/****** Object:  Trigger [dbo].[trg_HorarioGrupo_Horario]    Script Date: 11/24/2026 10:01:20 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO

-- Actualiza el horario condensado cada vez que se agrega,
-- modifica o elimina un horario de un grupo.
-- Formato: 8-10 LuMi
CREATE   TRIGGER [dbo].[trg_HorarioGrupo_Horario]
ON [dbo].[HorarioGrupo]
AFTER INSERT, UPDATE, DELETE
AS
BEGIN
    SET NOCOUNT ON;

    DECLARE @Grupos TABLE (
        CodigoPeriodo CHAR(10),
        CodigoAsignatura CHAR(8),
        NumeroGrupo CHAR(4)
    );

    DECLARE @Bloques TABLE (
        HoraInicio TIME,
        HoraFin TIME,
        PrimerDia TINYINT
    );

    DECLARE @per CHAR(10), @asig CHAR(8), @grp CHAR(4);
    DECLARE @ini TIME, @fin TIME;
    DECLARE @dias VARCHAR(20), @texto VARCHAR(30), @horario VARCHAR(200);

    -- Incluye tanto los grupos nuevos como los que perdieron un horario.
    INSERT INTO @Grupos
    SELECT CodigoPeriodo, CodigoAsignatura, NumeroGrupo FROM inserted
    UNION
    SELECT CodigoPeriodo, CodigoAsignatura, NumeroGrupo FROM deleted;

    WHILE EXISTS (SELECT 1 FROM @Grupos)
    BEGIN
        SELECT TOP 1
            @per = CodigoPeriodo,
            @asig = CodigoAsignatura,
            @grp = NumeroGrupo
        FROM @Grupos
        ORDER BY CodigoPeriodo, CodigoAsignatura, NumeroGrupo;

        SET @horario = '';

        DELETE FROM @Bloques;
        INSERT INTO @Bloques (HoraInicio, HoraFin, PrimerDia)
        SELECT HoraInicio, HoraFin, MIN(Dia)
        FROM dbo.HorarioGrupo
        WHERE CodigoPeriodo = @per
          AND CodigoAsignatura = @asig
          AND NumeroGrupo = @grp
        GROUP BY HoraInicio, HoraFin;

        WHILE EXISTS (SELECT 1 FROM @Bloques)
        BEGIN
            SELECT TOP 1 @ini = HoraInicio, @fin = HoraFin
            FROM @Bloques
            ORDER BY PrimerDia, HoraInicio;

            SET @dias = '';
            SELECT @dias = @dias + RTRIM(d.NombreCorto)
            FROM dbo.HorarioGrupo AS h
            INNER JOIN dbo.DiaSemana AS d ON d.Dia = h.Dia
            WHERE h.CodigoPeriodo = @per
              AND h.CodigoAsignatura = @asig
              AND h.NumeroGrupo = @grp
              AND h.HoraInicio = @ini
              AND h.HoraFin = @fin
            ORDER BY h.Dia;

            SET @texto = CAST(DATEPART(HOUR, @ini) AS VARCHAR(2));
            IF DATEPART(MINUTE, @ini) <> 0
                SET @texto = @texto + ':' + RIGHT('0' + CAST(DATEPART(MINUTE, @ini) AS VARCHAR(2)), 2);

            SET @texto = @texto + '-' + CAST(DATEPART(HOUR, @fin) AS VARCHAR(2));
            IF DATEPART(MINUTE, @fin) <> 0
                SET @texto = @texto + ':' + RIGHT('0' + CAST(DATEPART(MINUTE, @fin) AS VARCHAR(2)), 2);

            IF @horario <> '' SET @horario = @horario + ' ';
            SET @horario = @horario + @texto + ' ' + @dias;

            DELETE FROM @Bloques
            WHERE HoraInicio = @ini AND HoraFin = @fin;
        END

        IF LEN(@horario) > 60
            THROW 50004, 'El horario condensado supera los 60 caracteres.', 1;

        UPDATE dbo.Grupo
        SET Horario = NULLIF(@horario, '')
        WHERE CodigoPeriodo = @per
          AND CodigoAsignatura = @asig
          AND NumeroGrupo = @grp;

        DELETE FROM @Grupos
        WHERE CodigoPeriodo = @per
          AND CodigoAsignatura = @asig
          AND NumeroGrupo = @grp;
    END
END;

GO
ALTER TABLE [dbo].[HorarioGrupo] ENABLE TRIGGER [trg_HorarioGrupo_Horario]
GO
USE [master]
GO
ALTER DATABASE [AcadDB_SACX0001_CKHA0001] SET  READ_WRITE 
GO
